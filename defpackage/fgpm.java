package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgpm implements fgqd {
    private final fgqd[] a;
    private final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgpm(fgqd[] fgqdVarArr) {
        int iA;
        this.a = fgqdVarArr;
        int length = fgqdVarArr.length;
        int i = 0;
        while (true) {
            length--;
            if (length < 0) {
                this.b = i;
                return;
            }
            fgqd fgqdVar = fgqdVarArr[length];
            if (fgqdVar != null && (iA = fgqdVar.a()) > i) {
                i = iA;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqd
    public final int a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0041, code lost:
    
        if (r4 > r12) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0043, code lost:
    
        if (r4 != r12) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0045, code lost:
    
        if (r1 == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0049, code lost:
    
        return ~r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004a, code lost:
    
        if (r2 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x004c, code lost:
    
        r10.h(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004f, code lost:
    
        return r4;
     */
    @Override // defpackage.fgqd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(fgpz fgpzVar, CharSequence charSequence, int i) {
        int iC;
        int i2;
        int i3;
        Object objB = fgpzVar.b();
        boolean z = false;
        Object objB2 = null;
        int i4 = i;
        int i5 = i4;
        int i6 = 0;
        while (true) {
            fgqd[] fgqdVarArr = this.a;
            int length = fgqdVarArr.length;
            if (i6 >= length) {
                break;
            }
            fgqd fgqdVar = fgqdVarArr[i6];
            if (fgqdVar != null) {
                iC = fgqdVar.c(fgpzVar, charSequence, i);
                if (iC >= i) {
                    if (iC <= i4) {
                        continue;
                    } else {
                        if (iC >= charSequence.length() || (i3 = i6 + 1) >= length || fgqdVarArr[i3] == null) {
                            break;
                        }
                        objB2 = fgpzVar.b();
                        i4 = iC;
                    }
                } else if (iC < 0 && (i2 = ~iC) > i5) {
                    i5 = i2;
                }
                fgpzVar.h(objB);
                i6++;
            } else {
                if (i4 <= i) {
                    return i;
                }
                z = true;
            }
        }
        return iC;
    }
}
