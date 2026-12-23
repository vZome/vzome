
package com.vzome.core.math.symmetry;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.junit.Test;

import com.vzome.core.algebra.AlgebraicNumber;
import com.vzome.core.algebra.AlgebraicVector;
import com.vzome.core.algebra.AlgebraicVectors;
import com.vzome.core.algebra.PentagonField;
import com.vzome.core.math.RealVector;

public class SymmetryTest
{
    @Test
    public void testAxisIncidence()
    {
        IcosahedralSymmetry symm = new IcosahedralSymmetry( new PentagonField() );
        
        assertTrue( Arrays.equals( new int[]{ 22, 50, 19 }, symm .getIncidentOrientations( 10 ) ) );
        assertTrue( Arrays.equals( new int[]{ 20, 52, 17 }, symm .getIncidentOrientations( 44 ) ) );
    }
    
    @Test
    public void testGetAxis()
    {
        RealVector vector = new RealVector( 0.1, 0.1, 3.0 ); // should be orientation -47
        IcosahedralSymmetry symm = new IcosahedralSymmetry( new PentagonField() );
        
        Direction orbit = symm .getDirection( "red" );
        Axis axis = orbit .getAxis( vector );
        Axis expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "blue" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "yellow" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "green" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "orange" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "purple" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "black" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "turquoise" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "rose" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "maroon" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "olive" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "lavender" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "navy" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "sulfur" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "spruce" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "cinnamon" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "apple" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "coral" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "sand" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );

        orbit = symm .getDirection( "brown" );
        axis = orbit .getAxis( vector );
        expected = orbit .getAxisBruteForce( vector );
        assertEquals( expected, axis );
    }
    
    @Test
    public void testGetAxis2()
    {
        IcosahedralSymmetry symm = new IcosahedralSymmetry( new PentagonField() );
        
        Direction orbit = symm .getDirection( "turquoise" );
        Axis expected = orbit .getAxis( Symmetry.MINUS, 23 );
        
        AlgebraicVector vector = expected .normal();
        Axis actual = symm .getAxis( vector );
        assertEquals( expected, actual );
    }
    
    @Test
    public void testTetrahedral()
    {
        IcosahedralSymmetry symm = new IcosahedralSymmetry( new PentagonField() );
        
        Axis greenZone = symm .getDirection( "green" ) .getAxis( Symmetry.MINUS, 23 );
        Axis blueZone = symm .getDirection( "blue" ) .getAxis( Symmetry.PLUS, 31 );
        
        int[] blueSubgroup = symm .subgroup( "blue", blueZone );
        int[] greenSubgroup = symm .subgroup( "green", greenZone );
        assertTrue( Arrays .equals( blueSubgroup, greenSubgroup ) );

        greenZone = symm .getDirection( "green" ) .getAxis( Symmetry.PLUS, 7 );
        blueZone = symm .getDirection( "blue" ) .getAxis( Symmetry.MINUS, 15 );
        
        blueSubgroup = symm .subgroup( "blue", blueZone );
        greenSubgroup = symm .subgroup( "green", greenZone );
        assertTrue( Arrays .equals( blueSubgroup, greenSubgroup ) );

        greenZone = symm .getDirection( "green" ) .getAxis( Symmetry.PLUS, 22 );
        blueZone = symm .getDirection( "green" ) .getAxis( Symmetry.MINUS, 51 );
        
        blueSubgroup = symm .subgroup( "green", blueZone );
        greenSubgroup = symm .subgroup( "green", greenZone );
        assertTrue( Arrays .equals( blueSubgroup, greenSubgroup ) );
    }

    /**
     * Repeatedly scaling a model down by 1/phi gives vectors whose coefficients grow
     * while their values shrink, so toRealVector() loses all precision through cancellation,
     * eventually evaluating to exactly zero.  getAxis() must still find the right zone,
     * since a tiny panel normal used to throw a NullPointerException here.
     * 
     * Only the orbit and the line are checked, not the sense.  Direction.getAxis( AlgebraicVector )
     * still decides the sense from a floating-point dot product, which suffers the same cancellation,
     * so very tiny vectors can get the antiparallel axis.  That is harmless for panels.
     */
    @Test
    public void testGetAxisForTinyVectors()
    {
        PentagonField field = new PentagonField();
        IcosahedralSymmetry symm = new IcosahedralSymmetry( field );
        AlgebraicNumber shorter = field .createPower( -1 );

        for ( String color : new String[]{ "blue", "red", "yellow", "green" } ) {
            Direction orbit = symm .getDirection( color );
            Axis expected = orbit .getAxis( Symmetry.PLUS, 17 );
            AlgebraicVector vector = expected .normal();
            for ( int i = 0; i < 60; i++ ) {
                vector = vector .scale( shorter );
                Axis actual = symm .getAxis( vector );
                String message = color + " scaled down " + (i+1) + " times";
                assertNotNull( message, actual );
                assertEquals( message, orbit, actual .getDirection() );
                assertTrue( message, AlgebraicVectors .areParallel( expected .normal(), actual .normal() ) );
            }
        }
    }
}
