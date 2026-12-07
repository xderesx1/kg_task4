package com.cgvsu.model;

import java.util.ArrayList;
import java.util.List;

public class MeshTriangulator {
    public List<Polygon> triangulate(Polygon face) {
        List<Polygon> triangulated = new ArrayList<>();
        int cornerCount = face.getVertexIndices().size();
        boolean hasCompleteUv = face.getTextureVertexIndices().size() == cornerCount;

        for (int i = 1; i + 1 < cornerCount; i++) {
            Polygon triangle = new Polygon();
            ArrayList<Integer> vertices = new ArrayList<>();
            ArrayList<Integer> uv = new ArrayList<>();

            for (int position : new int[]{0, i, i + 1}){
                vertices.add(face.getVertexIndices().get(position));

                if (hasCompleteUv) {
                    uv.add(face.getTextureVertexIndices().get(position));
                }
            }

            triangle.setVertexIndices(vertices);
            if (!uv.isEmpty()) {
                triangle.setTextureVertexIndices(uv);
            }

            triangulated.add(triangle);
        }

        return triangulated;
    }
}
