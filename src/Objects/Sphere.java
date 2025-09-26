package Objects;
import Base.*;

public class Sphere extends Mesh
{
    public Sphere(double radius, int detailLevel, double x, double y, double z, double rotX, double rotY, double rotZ)
    {
        vertices.clear();
        edges.clear();
        faces.clear();

        int latSegments = detailLevel;  // number of latitude segments
        int lonSegments = detailLevel * 2; // number of longitude segments

        for (int lat = 0; lat <= latSegments; lat++)
        {
            double theta = Math.PI * lat / latSegments; // 0 to PI
            double sinTheta = Math.sin(theta);
            double cosTheta = Math.cos(theta);

            for (int lon = 0; lon < lonSegments; lon++)
            {
                double phi = 2 * Math.PI * lon / lonSegments; // 0 to 2PI
                double sinPhi = Math.sin(phi);
                double cosPhi = Math.cos(phi);

                double vx = radius * sinTheta * cosPhi;
                double vy = radius * cosTheta;
                double vz = radius * sinTheta * sinPhi;

                vertices.add(new Vertex(vx, vy, vz));
            }
        }

        // faces
        for (int lat = 0; lat < latSegments; lat++)
        {
            for (int lon = 0; lon < lonSegments; lon++)
            {
                int current = lat * lonSegments + lon;
                int next = current + lonSegments;

                int nextLon = (lon + 1) % lonSegments;

                // triangle 1
                Face f1 = new Face(
                    vertices.get(current),
                    vertices.get(next),
                    vertices.get(lat * lonSegments + nextLon)
                );
                faces.add(f1);

                // triangle 2
                Face f2 = new Face(
                    vertices.get(next),
                    vertices.get(next + nextLon - lon),
                    vertices.get(lat * lonSegments + nextLon)
                );
                faces.add(f2);
            }
        }


        super.move(x, y, z);

        super.rotate(rotX, rotY, rotZ);
    }
}