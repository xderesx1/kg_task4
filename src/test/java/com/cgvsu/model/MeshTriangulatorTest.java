package com.cgvsu.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class MeshTriangulatorTest {
    @Test
    public void testTriangulateOnQuadWithFullUv(){
        MeshTriangulator meshTriangulator = new MeshTriangulator();
        Polygon face = new Polygon();
        face.setVertexIndices(new ArrayList<>(List.of(0,1,3,2)));
        face.setTextureVertexIndices(new ArrayList<>(List.of(0,1,2,3)));

        List<Polygon> polygons = meshTriangulator.triangulate(face);
        Assertions.assertEquals(2, polygons.size());
        Assertions.assertEquals(List.of(0,1,3), polygons.get(0).getVertexIndices());
        Assertions.assertEquals(List.of(0,1,2), polygons.get(0).getTextureVertexIndices());
        Assertions.assertEquals(List.of(0,3,2), polygons.get(1).getVertexIndices());
        Assertions.assertEquals(List.of(0,2,3), polygons.get(1).getTextureVertexIndices());
    }

    @Test
    public void testTriangulateOnQuadWithoutFullUv(){
        MeshTriangulator meshTriangulator = new MeshTriangulator();
        Polygon face = new Polygon();
        face.setVertexIndices(new ArrayList<>(List.of(0,1,3,2)));
        face.setTextureVertexIndices(new ArrayList<>(List.of(0,1,2)));

        List<Polygon> polygons = meshTriangulator.triangulate(face);
        Assertions.assertEquals(2, polygons.size());
        Assertions.assertTrue(polygons.get(0).getTextureVertexIndices().isEmpty());
        Assertions.assertTrue(polygons.get(1).getTextureVertexIndices().isEmpty());
    }
}
