import fs from "node:fs";
import path from "node:path";
import { feedPlugin } from "@11ty/eleventy-plugin-rss";

const feedAuthor = { name: "Scott Vorthmann" };

// The geometry blog (nested vzome-sharing repo) is published under /geometry/
const SHARING = "vzome-sharing";
const toGeometry = file => file .replace( `${SHARING}/`, "geometry/" );

// Folders of static files (talks, slides, reveal-js, etc.) that need to be copied.
//  The dated share folders are deliberately excluded; they load from raw.githubusercontent.com.
const SHARING_STATIC_DIRS = [ "assets", "talks", "g4g", "zome-primer", "experiment" ];

const hasFrontMatter = file => {
  const fd = fs.openSync( file, "r" );
  const buffer = Buffer.alloc( 3 );
  fs.readSync( fd, buffer, 0, 3, 0 );
  fs.closeSync( fd );
  return buffer.toString() === "---";
}

// Jekyll copies HTML files without front matter verbatim; 11ty would template them
//  (and wrap them in the page layout), so we find them and pass them through instead.
const findPlainHtml = dir => fs .readdirSync( dir, { recursive: true } )
  .filter( file => !/^(\.git|_site|_layouts|_includes)(\/|$)/.test( file ) )
  .map( file => path.join( dir, file ) )
  .filter( file => file.endsWith( ".html" ) && !hasFrontMatter( file ) );

// Exclude template files from the static folder copies; 11ty builds those.
const isStaticFile = file => !file.endsWith( ".md" ) && !file.endsWith( ".DS_Store" )
  && !( file.endsWith( ".html" ) && hasFrontMatter( file ) );

export default async function (eleventyConfig) {
	// Output directory: _site

	eleventyConfig.addPassthroughCopy("assets");
	eleventyConfig.addPassthroughCopy("media");

  if ( fs.existsSync( SHARING ) ) {
    for ( const dir of SHARING_STATIC_DIRS ) {
      const src = `${SHARING}/${dir}`;
      eleventyConfig.addPassthroughCopy( { [ src ]: toGeometry( src ) },
        { filter: file => isStaticFile( path.join( src, file ) ) } );
    }
    for ( const file of findPlainHtml( SHARING ) ) {
      eleventyConfig.ignores.add( file );
      if ( !SHARING_STATIC_DIRS .some( dir => file.startsWith( `${SHARING}/${dir}/` ) ) )
        eleventyConfig.addPassthroughCopy( { [ file ]: toGeometry( file ) } );
    }
  }

  eleventyConfig.addGlobalData("layout", "page");
  eleventyConfig.addGlobalData("page-type", "page");

	// eleventyConfig.addLayoutAlias("vzome", "vzome-sharing/_layouts/vzome.html");

  eleventyConfig.addLiquidFilter( "relative_url", value => value );

  eleventyConfig.addCollection( "geomPublished", (collectionsApi) => {
		return collectionsApi .getFilteredByTag("posts") .filter( item => item.data.published !== false );
  });

  eleventyConfig.addCollection( "newsPublished", (collectionsApi) => {
		return collectionsApi .getFilteredByTag("news") .filter( item => item.data.published !== false );
  });

  eleventyConfig.addPlugin( feedPlugin, {
    type: "atom",
    outputPath: "/feed.xml",
    collection: { name: "newsPublished", limit: 20 },
    metadata: {
      language: "en",
      title: "vZome News",
      subtitle: "News and release notes for vZome",
      base: "https://www.vzome.com/",
      author: feedAuthor,
    },
  });

  eleventyConfig.addPlugin( feedPlugin, {
    type: "atom",
    outputPath: "/geometry/feed.xml",
    collection: { name: "geomPublished", limit: 20 },
    metadata: {
      language: "en",
      title: "vZome Geometry",
      subtitle: "Geometry blog, featuring designs made with vZome",
      base: "https://www.vzome.com/geometry/",
      author: feedAuthor,
    },
  });

};