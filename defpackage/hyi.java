package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hyi implements hyb {
    public static final hyr a = new hyu(new fdat() { // from class: hyf
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
        @Override // defpackage.fdat
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object a(Object obj, Object obj2) {
            int i;
            hyi hyiVar = (hyi) obj2;
            Map map = hyiVar.b;
            cuz cuzVar = hyiVar.c;
            Object[] objArr = cuzVar.b;
            Object[] objArr2 = cuzVar.c;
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
                                int i5 = (i2 << 3) + i4;
                                hyiVar.a((hyk) objArr2[i5], map, objArr[i5]);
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
            if (map.isEmpty()) {
                return null;
            }
            return map;
        }
    }, new fdap() { // from class: hyg
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            return new hyi((Map) obj);
        }
    });
    public final Map b;
    public final cuz c;
    public hyk d;
    private final fdap e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hyi() {
        this((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(hyk hykVar, Map map, Object obj) {
        Map mapB = hykVar.b();
        if (mapB.isEmpty()) {
            map.remove(obj);
        } else {
            map.put(obj, mapB);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hyb
    public final void c(final Object obj, final fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(533563200);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(obj) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(this) ? 128 : 256;
        }
        if (hmlVarC.J((i2 & 147) != 146, i2 & 1)) {
            hmlVarC.K(obj);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj2 = hmk.a;
            if (objS == obj2) {
                fdap fdapVar = this.e;
                if (!((Boolean) fdapVar.invoke(obj)).booleanValue()) {
                    throw new IllegalArgumentException(a.h(obj, "Type of the key ", " is not supported. On Android you can only use types which can be stored inside the Bundle."));
                }
                Map map = (Map) this.b.get(obj);
                hpt hptVar = hyo.a;
                hyq hyqVar = new hyq(new hym(map, fdapVar));
                hmwVar.af(hyqVar);
                objS = hyqVar;
            }
            final hyq hyqVar2 = (hyq) objS;
            hnj.b(new hpu[]{hyo.a.c(hyqVar2), pjg.a.c(hyqVar2)}, fdatVar, hmlVarC, (i2 & 112) | 8);
            fctx fctxVar = fctx.a;
            boolean zF = hmlVarC.F(this) | hmlVarC.F(obj) | hmlVarC.F(hyqVar2);
            Object objS2 = hmwVar.S();
            if (zF || objS2 == obj2) {
                objS2 = new fdap() { // from class: hyd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        hyi hyiVar = this.a;
                        cuz cuzVar = hyiVar.c;
                        Object obj4 = obj;
                        if (cuzVar.g(obj4)) {
                            throw new IllegalArgumentException(a.h(obj4, "Key ", " was used multiple times "));
                        }
                        hyq hyqVar3 = hyqVar2;
                        hyiVar.b.remove(obj4);
                        cuzVar.e(obj4, hyqVar3);
                        return new hyh(hyiVar, obj4, hyqVar3);
                    }
                };
                hmwVar.af(objS2);
            }
            hob.c(fctxVar, (fdap) objS2, hmlVarC);
            hmlVarC.q();
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: hye
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    hyi hyiVar = this.a;
                    Object obj5 = obj;
                    int i4 = i;
                    hyiVar.c(obj5, fdatVar, (hml) obj3, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public hyi(Map map) {
        this.b = map;
        long[] jArr = cvp.a;
        this.c = new cuz((byte[]) null);
        this.e = new fdap() { // from class: hyc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                hyk hykVar = this.a.d;
                return Boolean.valueOf(hykVar != null ? hykVar.d(obj) : true);
            }
        };
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (wrap:java.util.LinkedHashMap:0x0002: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:4) call: java.util.LinkedHashMap.<init>():void type: CONSTRUCTOR)
     A[MD:(java.util.Map):void (m)] (LINE:5) call: hyi.<init>(java.util.Map):void type: THIS */
    public /* synthetic */ hyi(byte[] bArr) {
        this(new LinkedHashMap());
    }
}
