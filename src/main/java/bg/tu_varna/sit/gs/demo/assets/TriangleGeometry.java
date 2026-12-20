package bg.tu_varna.sit.gs.demo.assets;

import bg.tu_varna.sit.gs.demo.Danni;
import bg.tu_varna.sit.gs.mesh.Geometry;
import bg.tu_varna.sit.gs.mesh.VertexAttribute;

public class TriangleGeometry extends Geometry {
    public TriangleGeometry() {
        setData(createVertices());
        setAttributes(new VertexAttribute[]{
                new VertexAttribute(0, 3),
                new VertexAttribute(1, 3)
        });
        setStride(6 * Float.BYTES); // 3 for position + 3 for color
    }

    private float[] createVertices() {
        return Danni.VERTICES;
    }
}
