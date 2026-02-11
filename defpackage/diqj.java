package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class diqj implements diqp {
    public final String a;
    public final dirz b;
    private final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public diqj() {
        this(null, 0 == true ? 1 : 0, 7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof diqj)) {
            return false;
        }
        diqj diqjVar = (diqj) obj;
        int i = diqjVar.c;
        return fdbq.f(this.a, diqjVar.a) && fdbq.f(this.b, diqjVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.a;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CalendarEvent(count=0, contentDescription=" + this.a + ", style=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ diqj(String str, dirz dirzVar, int i) {
        dirzVar = (i & 4) != 0 ? new dirz(null) : dirzVar;
        str = (i & 2) != 0 ? null : str;
        dirzVar.getClass();
        this.c = 0;
        this.a = str;
        this.b = dirzVar;
    }
}
