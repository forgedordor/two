package defpackage;

import j$.time.ZoneId;
import j$.util.DesugarTimeZone;
import j$.util.TimeZoneRetargetInterface;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ferg extends TimeZone implements TimeZoneRetargetInterface {
    private static final long serialVersionUID = -5620979316746547234L;
    private final fesp a;
    private final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected ferg() {
        this.a = null;
        this.b = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ferg fergVar = (ferg) obj;
        if (this.b != fergVar.b) {
            return false;
        }
        fesp fespVar = this.a;
        return fespVar == null ? fergVar.a == null : fespVar.equals(fergVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.TimeZone
    public final int getOffset(int i, int i2, int i3, int i4, int i5, int i6) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(0, i);
        calendar.set(1, i2);
        calendar.set(2, i3);
        calendar.set(6, i4);
        calendar.set(7, i5);
        calendar.set(14, i6);
        ferq ferqVarC = this.a.c(new fenh(calendar.getTime()));
        if (ferqVarC != null) {
            return (int) ((fewj) ferqVarC.a("TZOFFSETTO")).c.a;
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.TimeZone
    public final int getRawOffset() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        fesp fespVar = this.a;
        return ((fespVar != null ? fespVar.hashCode() : 0) * 31) + this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.TimeZone
    public final boolean inDaylightTime(Date date) {
        ferq ferqVarC = this.a.c(new fenh(date));
        return ferqVarC != null && (ferqVarC instanceof ferp);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.TimeZone
    public final void setRawOffset(int i) {
        throw new UnsupportedOperationException("Updates to the VTIMEZONE object must be performed directly");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.TimeZone, j$.util.TimeZoneRetargetInterface
    public final /* synthetic */ ZoneId toZoneId() {
        return DesugarTimeZone.toZoneId(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.TimeZone
    public final boolean useDaylightTime() {
        return !this.a.c.a("DAYLIGHT").isEmpty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r9v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0030 A[PHI: r0
      0x0030: PHI (r0v6 fenb) = (r0v5 fenb), (r0v9 fenb) binds: [B:3:0x001f, B:5:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ferg(fesp fespVar) {
        ferq ferqVar;
        fewj fewjVar;
        this.a = fespVar;
        setID(((fewg) fespVar.a("TZID")).c);
        fenb fenbVarA = fespVar.c.a("STANDARD");
        int i = 0;
        if (fenbVarA.isEmpty()) {
            fenbVarA = fespVar.c.a("DAYLIGHT");
            if (!fenbVarA.isEmpty()) {
                if (fenbVarA.size() > 1) {
                    fenh fenhVar = new fenh();
                    ferqVar = null;
                    fend fendVar = null;
                    for (int i2 = 0; i2 < fenbVarA.size(); i2++) {
                        ferq ferqVar2 = (ferq) fenbVarA.get(i2);
                        fend fendVarC = ferqVar2.c(fenhVar);
                        if (fendVarC != null && (fendVar == null || fendVarC.after(fendVar))) {
                            ferqVar = ferqVar2;
                            fendVar = fendVarC;
                        }
                    }
                } else {
                    ferqVar = (ferq) fenbVarA.get(0);
                }
                if (ferqVar != null && (fewjVar = (fewj) ferqVar.a("TZOFFSETTO")) != null) {
                    i = (int) fewjVar.c.a;
                }
            }
        }
        this.b = i;
    }

    @Override // java.util.TimeZone
    public final int getOffset(long j) {
        ferq ferqVarC = this.a.c(new fenh(j));
        if (ferqVarC == null) {
            return 0;
        }
        long j2 = ((fewj) ferqVarC.a("TZOFFSETTO")).c.a;
        int i = this.b;
        return j2 < ((long) i) ? i : (int) j2;
    }
}
