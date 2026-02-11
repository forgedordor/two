package defpackage;

import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fems implements Serializable {
    private static final long serialVersionUID = -1654118204678581940L;
    public final ferc a;
    public final fenb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fems() {
        ferc fercVar = new ferc();
        fenb fenbVar = new fenb();
        this.a = fercVar;
        this.b = fenbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final femz a() {
        fenb fenbVar = this.b;
        int size = fenbVar.size();
        int i = 0;
        while (i < size) {
            femz femzVar = (femz) fenbVar.get(i);
            i++;
            if (femzVar.a.equals("VTIMEZONE")) {
                return femzVar;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof fems)) {
            return super.equals(obj);
        }
        fems femsVar = (fems) obj;
        ffhf ffhfVar = new ffhf();
        ffhfVar.c(this.a, femsVar.a);
        ffhfVar.c(this.b, femsVar.b);
        return ffhfVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        ffhg ffhgVar = new ffhg();
        ffhgVar.c(this.a);
        ffhgVar.c(this.b);
        return ffhgVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("BEGIN:VCALENDAR\r\n");
        stringBuffer.append(this.a);
        stringBuffer.append(this.b);
        stringBuffer.append("END:VCALENDAR\r\n");
        return stringBuffer.toString();
    }
}
