package Objects;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import Base.*;

public class ObjImport
{
    public static Mesh loadOBJ(String filePath) throws IOException
    {
        Mesh mesh = new Mesh();
        ArrayList<double[]> textureCoords = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;

        while ((line = reader.readLine()) != null)
        {
            line = line.trim();
            if (line.startsWith("v "))
            {
                // vertex line
                String[] parts = line.split("\\s+");
                double x = Double.parseDouble(parts[1]);
                double y = Double.parseDouble(parts[2]);
                double z = Double.parseDouble(parts[3]);
                mesh.vertices.add(new Vertex(x, y, z));
            }
            else if (line.startsWith("vt "))
            {
                // texture coordinate line
                String[] parts = line.split("\\s+");
                double u = Double.parseDouble(parts[1]);
                double v = Double.parseDouble(parts[2]);
                textureCoords.add(new double[]{u, v});
            }
            else if (line.startsWith("f "))
            {
                // face line
                String[] parts = line.split("\\s+");
                ArrayList<Integer> vertexIndices = new ArrayList<>();
                ArrayList<Integer> textureIndices = new ArrayList<>();

                for (int i = 1; i < parts.length; i++)
                {
                    String[] vertexData = parts[i].split("/");

                    // vertex index
                    int vIdx = Integer.parseInt(vertexData[0]);
                    if (vIdx < 0) vIdx = mesh.vertices.size() + vIdx;
                    else vIdx = vIdx - 1;
                    vertexIndices.add(vIdx);

                    // texture coordinate index
                    if (vertexData.length > 1 && !vertexData[1].isEmpty())
                    {
                        int tIdx = Integer.parseInt(vertexData[1]);
                        if (tIdx < 0) tIdx = textureCoords.size() + tIdx;
                        else tIdx = tIdx - 1;
                        textureIndices.add(tIdx);
                    }
                    else
                    {
                        textureIndices.add(-1); // placeholder
                    }
                }


                if (vertexIndices.size() >= 3)
                {
                    for (int i = 1; i < vertexIndices.size() - 1; i++)
                    {
                        Face face = new Face(
                            mesh.vertices.get(vertexIndices.get(0)),
                            mesh.vertices.get(vertexIndices.get(i)),
                            mesh.vertices.get(vertexIndices.get(i + 1))
                        );

                        int t0 = textureIndices.get(0);
                        int t1 = textureIndices.get(i);
                        int t2 = textureIndices.get(i + 1);

                        if (t0 >= 0 && t1 >= 0 && t2 >= 0)
                        {
                            double[] uv1 = textureCoords.get(t0);
                            double[] uv2 = textureCoords.get(t1);
                            double[] uv3 = textureCoords.get(t2);

                            face.setUVCoordinates(
                                uv1[0], uv1[1],
                                uv2[0], uv2[1],
                                uv3[0], uv3[1]
                            );
                        }

                        mesh.faces.add(face);
                    }
                }
            }
        }

        reader.close();

        mesh.setPosition(new Vertex(0, 0, 0));

        return mesh;
    }
}