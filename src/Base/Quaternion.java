package Base;

public class Quaternion
{
    public double x, y, z, w;

    public Quaternion(double x, double y, double z, double w)
    {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }

    public static Quaternion identity()
    {
        return new Quaternion(0, 0, 0, 1);
    }
    
    public static Quaternion inverse(Quaternion q)
    {
    	double norm = q.x * q.x + q.y * q.y + q.z * q.z + q.w * q.w;
        if (norm > 0)
        {
        	double invNorm = 1.0f / norm;
            return new Quaternion(-q.x * invNorm, -q.y * invNorm, -q.z * invNorm, q.w * invNorm);
        }
        return new Quaternion(0, 0, 0, 0);
    }

    public static Quaternion createFromYawPitchRoll(double yaw, double pitch, double roll)
    {
    	double cy = Math.cos(yaw * 0.5);
    	double sy = Math.sin(yaw * 0.5);
    	double cp = Math.cos(pitch * 0.5);
    	double sp = Math.sin(pitch * 0.5);
    	double cr = Math.cos(roll * 0.5);
    	double sr = Math.sin(roll * 0.5);

        return new Quaternion(
            sr * cp * cy - cr * sp * sy,
            cr * sp * cy + sr * cp * sy,
            cr * cp * sy - sr * sp * cy,
            cr * cp * cy + sr * sp * sy
        );
    }

    public static double degreesToRadians(double degrees)
    {
        return degrees * (Math.PI / 180.0);
    }

    public static Quaternion createFromAxisAngle(Vertex axis, double angle)
    {
    	double halfAngle = angle * 0.5f;
    	double sin = Math.sin(halfAngle);
        return new Quaternion(
            axis.x * sin,
            axis.y * sin,
            axis.z * sin,
            Math.cos(halfAngle)
        );
    }

    public Quaternion multiply(Quaternion other)
    {
        return new Quaternion(
            this.w * other.x + this.x * other.w + this.y * other.z - this.z * other.y,
            this.w * other.y - this.x * other.z + this.y * other.w + this.z * other.x,
            this.w * other.z + this.x * other.y - this.y * other.x + this.z * other.w,
            this.w * other.w - this.x * other.x - this.y * other.y - this.z * other.z
        );
    }

    public static Vertex transform(Quaternion q, Vertex v)
    {
        Quaternion vq = new Quaternion(v.x, v.y, v.z, 0);
        Quaternion qInverse = new Quaternion(-q.x, -q.y, -q.z, q.w);
        Quaternion result = q.multiply(vq).multiply(qInverse);
        return new Vertex(result.x, result.y, result.z);
    }
}