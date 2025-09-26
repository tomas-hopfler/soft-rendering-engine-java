package Base;

public class Edge
{
	public Vertex Start, End;

	public Edge()
	{
		Start = new Vertex();
		End = new Vertex();
	}
	public Edge(Vertex start, Vertex end)
	{
		Start = start;
		End = end;
	}
	public Vertex Center()
	{
		return Vertex.divide(Vertex.add(Start, End), 2);
	}
}