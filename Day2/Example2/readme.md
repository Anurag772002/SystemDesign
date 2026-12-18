*Design a ChessPiece Class

While Writing the Class I can Think about Writing
The Coordinates(x,y) for a piece
The Color of the Piece
The Character name Like Pawn or Knight or Bishop
There is a Member Function Move() which is tells the Movement of a Piece
But this is problem cause different piece havee different Movement and If I Write allt the Movement in same function this Violates SRP (Single Responsibilty)
And Maybe in future we add extra piece which perform some extra move than we have to Add the New Move which Violates OCP (Open Close)
There are more problems  Like Suppose if King get Check so we cant move any other piecel only king will move  
and Another Case is when pawn reaches to 9th cell at that time wit will convert to different piece
and This also have some logic which is inside same fucnction whhich Violates SRP


So Now What we caan do is The Problem is Because of Name of the Pieces 
So what  we can do is create multiple classes for different different pieces like rook,knight,queen,king...etc
Which little bit improve the  SRP but this is also not Good


Class Parent > Coordinate (x,y) , Color piece  , Move(destX,destY)
Child Class Rook > @overide Move(destX,destY)
Child Class Bishop > @overide Move(destX,destY)
Child Class Knight > @overide Move(destX,destY) ......

So In parent class We are adding one more member function which is castle (it is a move bw king and Rook)
Now we overide this function in ever class which means we are inforcing some move is which is not possible for every piece
Second thing is move like if we pass the corridnates every piece except pawn can move backward 
But we pass this inside pawn we get Ilegal Excepetion becasuse this is not possible 

So we are inforcing piece to that thing which is not possible for them
Which Violates the third Solid Principle (Liskov Substitution Principle)

Liskov Subsitution Principle
Object of a Child Class Should be AS-IS substitutable in the Variables of parent Class 

ChessPiece K = new King();
ChessPiece k = new knight);
ChessPiece p1 = new  Pamn();

Ideally this kind of thing  is pretty Smooth but this is not
p1.castle() => this give exception
K.castle() => this will Perform  
This is not Good 

So what we can  do now ? 
Will we write the castle function in King class ? 
Now Suppose there is move which onlty perform by king and Queen so will we write that same function two times in King and Queen ? 
**
