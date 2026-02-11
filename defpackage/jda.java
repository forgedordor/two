package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jda extends fdbr implements fdap {
    public static final jda a = new jda();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jda() {
        super(1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    @Override // defpackage.fdap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        jft jftVar = (jft) obj;
        if (jftVar.B()) {
            jde jdeVar = jftVar.b;
            if (!jdeVar.l) {
                fdap fdapVarN = jftVar.a.n();
                cuz cuzVar = jdeVar.o;
                if (fdapVarN != null) {
                    jdeVar.Q(jftVar, 9223372034707292159L, 0L);
                    jdeVar.i = fdapVarN;
                } else if (cuzVar != null) {
                    Object[] objArr = cuzVar.c;
                    long[] jArr = cuzVar.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = i2 - length;
                                int i4 = 0;
                                while (true) {
                                    i = 8 - ((~i3) >>> 31);
                                    if (i4 >= i) {
                                        break;
                                    }
                                    if ((255 & j) < 128) {
                                        jdeVar.S((cva) objArr[(i2 << 3) + i4]);
                                    }
                                    j >>= 8;
                                    i4++;
                                }
                                if (i != 8) {
                                    break;
                                }
                                if (i2 == length) {
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    cuzVar.d();
                }
            }
        }
        return fctx.a;
    }
}
