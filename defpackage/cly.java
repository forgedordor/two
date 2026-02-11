package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class cly implements lvj {
    public final lvn a;
    public final clg b;
    private final lvn c;
    private final lvi d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cly() {
        clx clxVar = new clx(this);
        this.d = clxVar;
        lvn lvnVar = new lvn(this);
        this.c = lvnVar;
        this.a = new lvn(this);
        lvnVar.c(clxVar);
        this.b = new clg(lvnVar, new clk());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvj
    public final lvc P() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final clg a() {
        clg clgVar = this.b;
        clgVar.getClass();
        return clgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(lva lvaVar) {
        this.c.e(lvaVar);
    }

    public abstract clu c();
}
