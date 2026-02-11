package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eten {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4 A[EDGE_INSN: B:78:0x00a4->B:45:0x00a4 BREAK  A[LOOP:1: B:30:0x0078->B:36:0x0085]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int a(CharSequence charSequence, etei eteiVar) {
        int i;
        int iD;
        if ((eteiVar.b & 2) == 0) {
            return 2;
        }
        byte[] bArrI = eteiVar.c.I();
        if (bArrI.length == 0) {
            throw new IllegalArgumentException("matcher data cannot be empty");
        }
        etet etetVar = new etet(bArrI);
        eteu eteuVar = new eteu(charSequence);
        etes etesVar = new etes(etetVar);
        do {
            int iOrdinal = etew.g[etesVar.a(0) >>> 5].ordinal();
            i = 4;
            if (iOrdinal == 0) {
                int iB = etesVar.b();
                int iB2 = iB & 15;
                if ((iB & 16) != 0) {
                    iB2 = etesVar.b() + (iB2 << 8);
                }
                iD = etesVar.d(iB2);
            } else if (iOrdinal == 1) {
                int iB3 = etesVar.b();
                if (eteuVar.b()) {
                    if ((iB3 & 15) == eteuVar.a()) {
                    }
                } else if ((iB3 & 16) != 0) {
                }
            } else if (iOrdinal == 2) {
                int iB4 = etesVar.b();
                int i2 = iB4 & 15;
                int i3 = iB4 & 16;
                int i4 = i2 + 1;
                while (true) {
                    int i5 = i4 - 1;
                    if (i4 <= 0) {
                        break;
                    }
                    if (eteuVar.b()) {
                        eteuVar.a();
                        i4 = i5;
                    } else if (i3 != 0) {
                    }
                }
            } else if (iOrdinal == 3) {
                int iC = etesVar.c();
                if (eteuVar.b()) {
                    int iA = eteuVar.a();
                    iD = (iC & 2048) == 0 ? (iC & (1 << iA)) != 0 ? 1 : 3 : etesVar.e(((~iC) >>> iA) & 1);
                } else {
                    iD = (iC & 4096) != 0 ? 2 : 4;
                }
            } else if (iOrdinal == 4) {
                iD = etew.a(etesVar, eteuVar, 4);
            } else {
                if (iOrdinal != 5) {
                    throw null;
                }
                iD = etew.a(etesVar, eteuVar, 2);
            }
        } while (iD == 1);
        int i6 = iD - 1;
        if (i6 != 1) {
            i = i6 != 3 ? 2 : 3;
        } else if (true != eteuVar.b()) {
            i = 1;
        }
        if (i == 3) {
            return 2;
        }
        return i;
    }
}
