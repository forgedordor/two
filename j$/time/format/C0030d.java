package j$.time.format;

import java.util.ArrayList;

/* renamed from: j$.time.format.d, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C0030d implements InterfaceC0031e {
    public final InterfaceC0031e[] a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0030d(ArrayList arrayList, boolean z) {
        this((InterfaceC0031e[]) arrayList.toArray(new InterfaceC0031e[arrayList.size()]), z);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, IGET, ARITH, IPUT] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (r2 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002f, code lost:
    
        return true;
     */
    @Override // j$.time.format.InterfaceC0031e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(x xVar, StringBuilder sb) {
        int length = sb.length();
        boolean z = this.b;
        if (z) {
            xVar.c++;
        }
        try {
            for (InterfaceC0031e interfaceC0031e : this.a) {
                if (!interfaceC0031e.f(xVar, sb)) {
                    sb.setLength(length);
                }
            }
        } finally {
            if (z) {
                xVar.c--;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.time.format.InterfaceC0031e
    public final int j(v vVar, CharSequence charSequence, int i) {
        ArrayList arrayList = vVar.d;
        boolean z = this.b;
        InterfaceC0031e[] interfaceC0031eArr = this.a;
        int i2 = 0;
        if (!z) {
            int length = interfaceC0031eArr.length;
            while (i2 < length) {
                i = interfaceC0031eArr[i2].j(vVar, charSequence, i);
                if (i < 0) {
                    return i;
                }
                i2++;
            }
            return i;
        }
        B bC = vVar.c();
        bC.getClass();
        B b = new B();
        b.a.putAll(bC.a);
        b.b = bC.b;
        b.c = bC.c;
        b.d = bC.d;
        arrayList.add(b);
        int length2 = interfaceC0031eArr.length;
        int iJ = i;
        while (i2 < length2) {
            iJ = interfaceC0031eArr[i2].j(vVar, charSequence, iJ);
            if (iJ < 0) {
                arrayList.remove(arrayList.size() - 1);
                return i;
            }
            i2++;
        }
        arrayList.remove(arrayList.size() - 2);
        return iJ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        InterfaceC0031e[] interfaceC0031eArr = this.a;
        if (interfaceC0031eArr != null) {
            boolean z = this.b;
            sb.append(z ? "[" : "(");
            for (InterfaceC0031e interfaceC0031e : interfaceC0031eArr) {
                sb.append(interfaceC0031e);
            }
            sb.append(z ? "]" : ")");
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0030d(InterfaceC0031e[] interfaceC0031eArr, boolean z) {
        this.a = interfaceC0031eArr;
        this.b = z;
    }
}
