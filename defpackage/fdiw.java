package defpackage;

import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdiw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
    
        if (r0 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        r3 = defpackage.fdkb.a;
        r3 = r0.d;
        r1 = r3.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        if ((r1 instanceof defpackage.fdjf) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        r1 = ((defpackage.fdjf) r1).d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        r0.c.c = 536870911;
        r3.c(defpackage.fdid.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        return new defpackage.fdiu(r3, 2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final fdiu a(fcxy fcxyVar) {
        fdiu fdiuVar;
        if (!(fcxyVar instanceof fdye)) {
            return new fdiu(fcxyVar, 1);
        }
        fdhz fdhzVar = ((fdye) fcxyVar).f;
        while (true) {
            Object obj = fdhzVar.a;
            if (obj == null) {
                fdhzVar.c(fdyf.b);
                fdiuVar = null;
                break;
            }
            if (obj instanceof fdiu) {
                if (fdhzVar.d(obj, fdyf.b)) {
                    fdiuVar = (fdiu) obj;
                    break;
                }
            } else if (obj != fdyf.b && !(obj instanceof Throwable)) {
                Objects.toString(obj);
                throw new IllegalStateException("Inconsistent state ".concat(obj.toString()));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(fdis fdisVar, fdks fdksVar) {
        ((fdiu) fdisVar).D(new fdkt(fdksVar));
    }
}
