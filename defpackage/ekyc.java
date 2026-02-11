package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekyc extends ekye {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekyc() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekyc c() {
        return new ekyc(new ekxe(1.0d, 0.0d), ekxk.c());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekye
    public final ekxe a() {
        return new ekxe(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekye
    public final ekxk b() {
        return new ekxk(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekyd d() {
        return new ekyd(new ekxe(this.a), new ekxk(this.b));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(ekyd ekydVar) {
        this.a.f(ekydVar.a);
        this.b.i(ekydVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ekyc(ekxe ekxeVar, ekxk ekxkVar) {
        super(ekxeVar, ekxkVar);
    }
}
