public class FixetQueue implements ICharQ{
    private char[] q;
    private int putloc, getloc;
    public FixetQueue(int size) {
        q = new char[size];
        putloc = getloc = 0;
    }
    //помещение символа в очередь
    public void put(char ch)
        throws QueueFullException {
        if(putloc==q.length)
            throw new QueueFullException(q.length);
        q[putloc++] = ch;
    }
    //извлечение символа из очереди
    public char get()
        throws QueueEmptyException {
        if (getloc == putloc)
            throw new QueueEmptyException();
        return q[getloc++];
    }
}
