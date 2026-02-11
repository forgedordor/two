package j$.util.concurrent;

/* loaded from: classes9.dex */
public final class g extends k {
    public final k[] e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(k[] kVarArr) {
        super(-1, null, null);
        this.e = kVarArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001f, code lost:
    
        return r0;
     */
    @Override // j$.util.concurrent.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k a(int i, Object obj) {
        k kVarK;
        Object obj2;
        k[] kVarArr = this.e;
        loop0: while (true) {
            int length = kVarArr.length;
            if (length == 0 || (kVarK = ConcurrentHashMap.k(kVarArr, (length - 1) & i)) == null) {
                return null;
            }
            do {
                int i2 = kVarK.a;
                if (i2 == i && ((obj2 = kVarK.b) == obj || (obj2 != null && obj.equals(obj2)))) {
                    break loop0;
                }
                if (i2 >= 0) {
                    kVarK = kVarK.d;
                } else {
                    if (!(kVarK instanceof g)) {
                        return kVarK.a(i, obj);
                    }
                    kVarArr = ((g) kVarK).e;
                }
            } while (kVarK != null);
            return null;
        }
    }
}
