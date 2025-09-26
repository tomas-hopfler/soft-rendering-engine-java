package Scene;
import Base.*;

import java.util.Optional;

public class Camera
{
    private double fov;
    public Vertex position;
    public Vertex rotation;
    private double aspectRatio;
    private int screenWidth;
    private int screenHeight;
    private double viewDistance;

    public int type = 0;

    public Camera(Vertex position, Vertex rotation, int screenWidth, int screenHeight, double fov)
    {
        this.fov = fov;
        this.position = position;
        this.rotation = rotation;
        setResolution(screenWidth, screenHeight);
        this.viewDistance = 250;
    }

    public void setResolution(int screenWidth, int screenHeight)
    {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.aspectRatio = (double) screenWidth / screenHeight;
    }

    public void move(Vertex translation)
    {
    	double cosY = Math.cos(Math.toRadians(rotation.y));
    	double sinY = Math.sin(Math.toRadians(rotation.y));

        position = new Vertex(
            position.x + translation.x * cosY - translation.z * sinY,
            position.y + translation.y,
            position.z + translation.x * sinY + translation.z * cosY
        );
    }

    public void rotate(Vertex rotation)
    {
        Vertex newRotation = this.rotation;
        newRotation.x = Math.max(-90, Math.min(90, newRotation.x + rotation.x));

        newRotation.y += rotation.y;
        newRotation.z += rotation.z;

        newRotation.y = (newRotation.y + 360) % 360;

        this.rotation = newRotation;
    }

    public boolean isVertexVisible(Vertex vertex)
    {
        Optional<Vertex> projectedVertexOpt = project(vertex);
        
        if (!projectedVertexOpt.isPresent())
        {
            return false;
        }

        Vertex vc = projectedVertexOpt.get();
        return vc.x >= 0 && vc.x < screenWidth &&
               vc.y >= 0 && vc.y < screenHeight;
    }
    
    public Optional<Vertex> project(Vertex v)
    {
        if (Vertex.distance(position, v) < viewDistance)
        {
            Vertex cameraSpace = transformToCameraSpace(v);

            if (cameraSpace.z <= 0) return Optional.empty();

            double tanHalfFOV = Math.tan(Math.toRadians(fov * 0.5));
            double x = cameraSpace.x / (cameraSpace.z * tanHalfFOV * aspectRatio);
            double y = cameraSpace.y / (cameraSpace.z * tanHalfFOV);

            x = x * 0.5f + 0.5f;
            y = -y * 0.5f + 0.5f;

            x *= screenWidth;
            y *= screenHeight;

            return Optional.of(new Vertex(x, y, cameraSpace.z));
        }
        return Optional.empty();
    }

    public Vertex deproject(int screenX, int screenY)
    {
        // normalize screen coordinates
        double x = (screenX / (double)screenWidth) * 2 - 1;
        double y = -((screenY / (double)screenHeight) * 2 - 1);

        double tanHalfFOV = Math.tan(Math.toRadians(fov * 0.5));
        
        // calculate world space coordinates
        double worldX = x * -this.position.z * tanHalfFOV * aspectRatio;
        double worldY = y * -this.position.z * tanHalfFOV;

        // transform from camera space to world space
        Vertex cameraSpaceVertex = new Vertex(worldX, worldY, 0);
        return transformFromCameraSpace(cameraSpaceVertex);
    }
    
    public Vertex transformToCameraSpace(Vertex v)
    {
        Vertex translated = Vertex.subtract(v,position);

        double cosY = Math.cos(Math.toRadians(-rotation.y));
        double sinY = Math.sin(Math.toRadians(-rotation.y));
        double cosX = Math.cos(Math.toRadians(-rotation.x));
        double sinX = Math.sin(Math.toRadians(-rotation.x));
        double cosZ = Math.cos(Math.toRadians(-rotation.z));
        double sinZ = Math.sin(Math.toRadians(-rotation.z));

        double rotatedX = translated.x * cosY - translated.z * sinY;
        double rotatedZ = translated.x * sinY + translated.z * cosY;

        double finalY = translated.y * cosX - rotatedZ * sinX;
        double finalZ = translated.y * sinX + rotatedZ * cosX;

        double finalX = rotatedX * cosZ - finalY * sinZ;
        finalY = rotatedX * sinZ + finalY * cosZ;

        return new Vertex(finalX, finalY, finalZ);
    }
    public Vertex transformFromCameraSpace(Vertex v)
    {
        double cosY = Math.cos(Math.toRadians(rotation.y));
        double sinY = Math.sin(Math.toRadians(rotation.y));
        double cosX = Math.cos(Math.toRadians(rotation.x));
        double sinX = Math.sin(Math.toRadians(rotation.x));
        double cosZ = Math.cos(Math.toRadians(rotation.z));
        double sinZ = Math.sin(Math.toRadians(rotation.z));

        double unrotatedX = v.x * cosZ + v.y * sinZ;
        double unrotatedY = -v.x * sinZ + v.y * cosZ;

        double tempZ = v.z * cosX + unrotatedY * sinX;
        unrotatedY = -v.z * sinX + unrotatedY * cosX;

        double finalX = unrotatedX * cosY + tempZ * sinY;
        double finalZ = -unrotatedX * sinY + tempZ * cosY;

        return new Vertex(
            finalX + position.x,
            unrotatedY + position.y,
            finalZ + position.z
        );
    }

    public Vertex cameraToWorldMovement(Vertex cameraSpaceMovement)
    {
    	double cosY = Math.cos(Math.toRadians(rotation.y));
    	double sinY = Math.sin(Math.toRadians(rotation.y));

        return new Vertex(
            cameraSpaceMovement.x * cosY - cameraSpaceMovement.z * sinY,
            cameraSpaceMovement.y,
            cameraSpaceMovement.x * sinY + cameraSpaceMovement.z * cosY
        );
    }

    public double getFov() { return fov; }
    public void setFov(double fov) { this.fov = fov; }
    public Vertex getPosition() { return position; }
    public Vertex getRotation() { return rotation; }
    public double getAspectRatio() { return aspectRatio; }
    public int getScreenWidth() { return screenWidth; }
    public int getScreenHeight() { return screenHeight; }
    public double getViewDistance() { return viewDistance; }
    public void setViewDistance(double viewDistance) { this.viewDistance = viewDistance; }
}