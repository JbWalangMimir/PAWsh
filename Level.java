public class Level {

    public static int[][][] bases = {

	//l1 
        {
            {1,1,1,1,1,1,1},
        {1,4,0,0,0,4,1},
        {1,0,0,0,0,0,1},
        {1,4,0,0,0,4,1},
        {1,1,1,1,1,1,1}
        },

        //l2
        {
            {5,1,1,1,1,1,1,1},
	{5,1,0,0,0,0,0,1},
	{1,1,0,4,0,4,0,1},
	{1,0,0,0,0,0,0,1},
	{1,0,0,4,0,4,0,1},
	{1,1,0,0,0,0,0,1},
	{5,1,1,1,1,1,1,1}
        }
    };

    public static int[][][] objectsList = {

	//l1
        {
            {0,0,0,0,0,0,0},
        {0,0,0,2,0,0,0},
        {0,0,2,3,2,0,0},
        {0,0,0,2,0,0,0},
        {0,0,0,0,0,0,0}
        },

        //l2
        {
            {0,0,0,0,0,0,0,0},
	{0,0,0,0,0,0,0,0},
	{0,0,0,0,2,0,0,0},
	{0,3,0,2,0,2,0,0},
	{0,0,0,0,2,0,0,0},
	{0,0,0,0,0,0,0,0},
	{0,0,0,0,0,0,0,0}
        }
    };

    public static final int FLOOR = 0;
    public static final int WALL = 1;
    public static final int GOAL = 4;
    public static final int VOID = 5;

    public static final int EMPTY = 0;
    public static final int BOX = 2;
    public static final int PLAYER = 3;
}