package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class iao {
    public final fdap a;
    public boolean c;
    public ian f;
    private hze j;
    public final AtomicReference b = new AtomicReference(null);
    private final fdat g = new fdat() { // from class: iaj
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: java.util.Set[] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.fdat
        public final Object a(Object obj, Object obj2) {
            final iao iaoVar;
            AtomicReference atomicReference;
            Object obj3;
            Object objAh;
            Set set = (Set) obj;
            do {
                iaoVar = this.a;
                atomicReference = iaoVar.b;
                obj3 = atomicReference.get();
                if (obj3 == null) {
                    objAh = set;
                } else if (obj3 instanceof Set) {
                    objAh = fcva.g(obj3, set);
                } else {
                    if (!(obj3 instanceof List)) {
                        iao.g();
                        throw new fcta();
                    }
                    objAh = fcva.ah((Collection) obj3, fcva.b(set));
                }
            } while (!iah.a(atomicReference, obj3, objAh));
            if (iaoVar.f()) {
                iaoVar.a.invoke(new fdae() { // from class: iai
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        iao iaoVar2;
                        int i;
                        Object[] objArr;
                        int i2;
                        do {
                            iaoVar2 = iaoVar;
                            synchronized (iaoVar2.e) {
                                if (!iaoVar2.c) {
                                    iaoVar2.c = true;
                                    try {
                                        hum humVar = iaoVar2.d;
                                        Object[] objArr2 = humVar.a;
                                        int i3 = humVar.b;
                                        int i4 = 0;
                                        while (i4 < i3) {
                                            ian ianVar = (ian) objArr2[i4];
                                            cva cvaVar = ianVar.g;
                                            fdap fdapVar = ianVar.a;
                                            Object[] objArr3 = cvaVar.b;
                                            long[] jArr = cvaVar.a;
                                            int length = jArr.length - 2;
                                            if (length >= 0) {
                                                int i5 = 0;
                                                while (true) {
                                                    long j = jArr[i5];
                                                    objArr = objArr2;
                                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i6 = i5 - length;
                                                        int i7 = 0;
                                                        while (true) {
                                                            i = i3;
                                                            i2 = 8 - ((~i6) >>> 31);
                                                            if (i7 >= i2) {
                                                                break;
                                                            }
                                                            if ((j & 255) < 128) {
                                                                fdapVar.invoke(objArr3[(i5 << 3) + i7]);
                                                            }
                                                            j >>= 8;
                                                            i7++;
                                                            i3 = i;
                                                        }
                                                        if (i2 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        i = i3;
                                                    }
                                                    if (i5 == length) {
                                                        break;
                                                    }
                                                    i5++;
                                                    objArr2 = objArr;
                                                    i3 = i;
                                                }
                                            } else {
                                                i = i3;
                                                objArr = objArr2;
                                            }
                                            cvaVar.a();
                                            i4++;
                                            objArr2 = objArr;
                                            i3 = i;
                                        }
                                        iaoVar2.c = false;
                                    } finally {
                                    }
                                }
                            }
                        } while (iaoVar2.f());
                        return fctx.a;
                    }
                });
            }
            return fctx.a;
        }
    };
    private final fdap h = new fdap() { // from class: iak
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            iao iaoVar = this.a;
            synchronized (iaoVar.e) {
                ian ianVar = iaoVar.f;
                ianVar.getClass();
                Object obj2 = ianVar.b;
                obj2.getClass();
                int i = ianVar.d;
                cuq cuqVar = ianVar.c;
                if (cuqVar == null) {
                    cuqVar = new cuq((byte[]) null);
                    ianVar.c = cuqVar;
                    ianVar.f.e(obj2, cuqVar);
                }
                ianVar.a(obj, i, obj2, cuqVar);
            }
            return fctx.a;
        }
    };
    public final hum d = new hum(new ian[16]);
    public final Object e = new Object();
    private long i = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public iao(fdap fdapVar) {
        this.a = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void g() {
        hmz.h("Unexpected notification");
        throw new fcta();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        synchronized (this.e) {
            hum humVar = this.d;
            Object[] objArr = humVar.a;
            int i = humVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                ian ianVar = (ian) objArr[i2];
                ianVar.e.d();
                ianVar.f.d();
                ianVar.k.d();
                ianVar.l.clear();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj) {
        int i;
        int i2;
        synchronized (this.e) {
            hum humVar = this.d;
            int i3 = humVar.b;
            int i4 = 0;
            int i5 = 0;
            while (i4 < i3) {
                ian ianVar = (ian) humVar.a[i4];
                cuq cuqVar = (cuq) ianVar.f.b(obj);
                if (cuqVar == null) {
                    i = i4;
                } else {
                    Object[] objArr = cuqVar.b;
                    int[] iArr = cuqVar.c;
                    long[] jArr = cuqVar.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j = jArr[i6];
                            i = i4;
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i7 = i6 - length;
                                int i8 = 0;
                                while (true) {
                                    i2 = 8 - ((~i7) >>> 31);
                                    if (i8 >= i2) {
                                        break;
                                    }
                                    if ((j & 255) < 128) {
                                        int i9 = (i6 << 3) + i8;
                                        Object obj2 = objArr[i9];
                                        int i10 = iArr[i9];
                                        ianVar.b(obj, obj2);
                                    }
                                    j >>= 8;
                                    i8++;
                                }
                                if (i2 != 8) {
                                    break;
                                }
                                if (i6 == length) {
                                    break;
                                }
                                i6++;
                                i4 = i;
                            }
                        }
                    }
                }
                if (!ianVar.c()) {
                    i5++;
                } else if (i5 > 0) {
                    Object[] objArr2 = humVar.a;
                    objArr2[i - i5] = objArr2[i];
                }
                i4 = i + 1;
            }
            int i11 = i3 - i5;
            fcur.d(humVar.a, null, i11, i3);
            humVar.b = i11;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, fdap fdapVar, fdae fdaeVar) throws Throwable {
        Object obj2;
        ian ianVar;
        cuq cuqVar;
        long j;
        int i;
        int i2;
        int i3;
        synchronized (this.e) {
            hum humVar = this.d;
            Object[] objArr = humVar.a;
            int i4 = humVar.b;
            int i5 = 0;
            while (true) {
                if (i5 >= i4) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i5];
                if (((ian) obj2).a == fdapVar) {
                    break;
                } else {
                    i5++;
                }
            }
            ianVar = (ian) obj2;
            if (ianVar == null) {
                fdapVar.getClass();
                fdcm.e(fdapVar, 1);
                ianVar = new ian(fdapVar);
                humVar.n(ianVar);
            }
        }
        ian ianVar2 = this.f;
        long j2 = this.i;
        if (j2 != -1 && j2 != hxr.a()) {
            hpq.a("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j2 + "), currentThread={id=" + hxr.a() + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        }
        try {
            this.f = ianVar;
            this.i = hxr.a();
            fdap fdapVar2 = this.h;
            Object obj3 = ianVar.b;
            cuq cuqVar2 = ianVar.c;
            int i6 = ianVar.d;
            ianVar.b = obj;
            ianVar.c = (cuq) ianVar.f.f(obj);
            if (ianVar.d == -1) {
                ianVar.d = ial.a(hzt.b().v());
            }
            hnv hnvVar = ianVar.i;
            hum humVarA = hrp.a();
            try {
                humVarA.n(hnvVar);
                hzf.d(fdapVar2, fdaeVar);
                humVarA.c(humVarA.b - 1);
                Object obj4 = ianVar.b;
                obj4.getClass();
                int i7 = ianVar.d;
                cuq cuqVar3 = ianVar.c;
                if (cuqVar3 != null) {
                    try {
                        long[] jArr = cuqVar3.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            cuqVar = cuqVar2;
                            int i8 = 0;
                            while (true) {
                                long j3 = jArr[i8];
                                j = j2;
                                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i9 = ~(i8 - length);
                                    int i10 = 0;
                                    while (true) {
                                        i = 8 - (i9 >>> 31);
                                        if (i10 >= i) {
                                            break;
                                        }
                                        if ((j3 & 255) < 128) {
                                            int i11 = (i8 << 3) + i10;
                                            i2 = i9;
                                            try {
                                                Object obj5 = cuqVar3.b[i11];
                                                i3 = i10;
                                                if (cuqVar3.c[i11] != i7) {
                                                    ianVar.b(obj4, obj5);
                                                    cuqVar3.b(i11);
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j2 = j;
                                                this.f = ianVar2;
                                                this.i = j2;
                                                throw th;
                                            }
                                        } else {
                                            i2 = i9;
                                            i3 = i10;
                                        }
                                        j3 >>= 8;
                                        i10 = i3 + 1;
                                        i9 = i2;
                                    }
                                    if (i != 8) {
                                        break;
                                    }
                                    if (i8 == length) {
                                        break;
                                    }
                                    i8++;
                                    j2 = j;
                                }
                            }
                        } else {
                            j = j2;
                            cuqVar = cuqVar2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        this.f = ianVar2;
                        this.i = j2;
                        throw th;
                    }
                }
                ianVar.b = obj3;
                ianVar.c = cuqVar;
                ianVar.d = i6;
                this.f = ianVar2;
                this.i = j;
            } catch (Throwable th3) {
                humVarA.c(humVarA.b - 1);
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        this.j = hzf.i(this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        hze hzeVar = this.j;
        if (hzeVar != null) {
            hzeVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:352:0x06d7 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:355:0x06b6 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:392:0x05c5 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v77, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v78, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v79, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0288 A[PHI: r25
      0x0288: PHI (r25v48 int) = (r25v47 int), (r25v49 int) binds: [B:120:0x025f, B:128:0x0286] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ae A[Catch: all -> 0x06c8, TryCatch #2 {all -> 0x06c8, blocks: (B:45:0x00b7, B:47:0x00bd, B:159:0x0317, B:51:0x00cd, B:53:0x00d3, B:55:0x00d9, B:57:0x00dd, B:60:0x00f2, B:62:0x0102, B:64:0x010d, B:66:0x0113, B:68:0x012e, B:69:0x0130, B:71:0x0140, B:73:0x0146, B:75:0x014a, B:78:0x015b, B:80:0x016b, B:82:0x0176, B:84:0x017c, B:86:0x018c, B:99:0x01d4, B:92:0x019e, B:93:0x01a9, B:95:0x01ba, B:134:0x02a8, B:136:0x02ae, B:138:0x02b2, B:141:0x02bf, B:143:0x02cb, B:145:0x02d8, B:147:0x02de, B:148:0x02e8, B:154:0x02f7, B:155:0x02fa, B:105:0x01fc, B:107:0x0212, B:109:0x0230, B:110:0x0232, B:112:0x023e, B:114:0x0244, B:116:0x0248, B:119:0x0255, B:121:0x0261, B:123:0x026e, B:125:0x0274, B:126:0x027e, B:130:0x028a, B:131:0x028d, B:132:0x0293, B:280:0x05c7, B:282:0x05cd, B:284:0x05d3, B:286:0x05eb, B:288:0x05ef, B:291:0x05fc, B:293:0x060b, B:295:0x0618, B:297:0x061e, B:299:0x062e, B:301:0x0642, B:303:0x064c, B:309:0x0668, B:317:0x069c, B:310:0x0672, B:312:0x0683, B:314:0x068e, B:318:0x06a6, B:166:0x0357, B:168:0x037c, B:169:0x038f, B:171:0x0395, B:173:0x039d, B:177:0x03a9, B:179:0x03b1, B:181:0x03b7, B:183:0x03bb, B:186:0x03c8, B:188:0x03d5, B:190:0x03e2, B:192:0x03e8, B:194:0x0403, B:195:0x0405, B:197:0x0417, B:199:0x041d, B:201:0x0421, B:204:0x0432, B:206:0x0440, B:208:0x044d, B:210:0x0453, B:212:0x0463, B:224:0x04a8, B:218:0x0477, B:219:0x047e, B:220:0x048c, B:258:0x0565, B:260:0x056b, B:262:0x056f, B:265:0x057c, B:267:0x0588, B:269:0x0595, B:271:0x059b, B:272:0x05a5, B:276:0x05b1, B:277:0x05b4, B:230:0x04d5, B:231:0x04e4, B:233:0x04f6, B:234:0x04f8, B:236:0x0504, B:238:0x050a, B:240:0x050e, B:243:0x051b, B:245:0x0527, B:247:0x0534, B:249:0x053a, B:250:0x0544, B:254:0x0550, B:255:0x0553, B:256:0x0559), top: B:348:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0315 A[EDGE_INSN: B:375:0x0315->B:158:0x0315 BREAK  A[LOOP:8: B:141:0x02bf->B:154:0x02f7], PHI: r3 r25 r29 r30 r34 r35 r36 r37 r38 r40 r44
      0x0315: PHI (r3v28 java.util.HashMap) = (r3v29 java.util.HashMap), (r3v31 java.util.HashMap), (r3v31 java.util.HashMap), (r3v31 java.util.HashMap) binds: [B:157:0x0306, B:135:0x02ac, B:139:0x02bb, B:375:0x0315] A[DONT_GENERATE, DONT_INLINE]
      0x0315: PHI (r25v38 int) = (r25v36 int), (r25v39 int), (r25v39 int), (r25v42 int) binds: [B:157:0x0306, B:135:0x02ac, B:139:0x02bb, B:375:0x0315] A[DONT_GENERATE, DONT_INLINE]
      0x0315: PHI (r29v21 int) = (r29v22 int), (r29v26 int), (r29v26 int), (r29v26 int) binds: [B:157:0x0306, B:135:0x02ac, B:139:0x02bb, B:375:0x0315] A[DONT_GENERATE, DONT_INLINE]
      0x0315: PHI (r30v10 long) = (r30v11 long), (r30v12 long), (r30v12 long), (r30v12 long) binds: [B:157:0x0306, B:135:0x02ac, B:139:0x02bb, B:375:0x0315] A[DONT_GENERATE, DONT_INLINE]
      0x0315: PHI (r34v8 java.util.Set) = (r34v9 java.util.Set), (r34v11 java.util.Set), (r34v11 java.util.Set), (r34v11 java.util.Set) binds: [B:157:0x0306, B:135:0x02ac, B:139:0x02bb, B:375:0x0315] A[DONT_GENERATE, DONT_INLINE]
      0x0315: PHI (r35v8 java.lang.Object[]) = (r35v9 java.lang.Object[]), (r35v11 java.lang.Object[]), (r35v11 java.lang.Object[]), (r35v11 java.lang.Object[]) binds: [B:157:0x0306, B:135:0x02ac, B:139:0x02bb, B:375:0x0315] A[DONT_GENERATE, DONT_INLINE]
      0x0315: PHI (r36v8 int) = (r36v9 int), (r36v11 int), (r36v11 int), (r36v11 int) binds: [B:157:0x0306, B:135:0x02ac, B:139:0x02bb, B:375:0x0315] A[DONT_GENERATE, DONT_INLINE]
      0x0315: PHI (r37v8 int) = (r37v9 int), (r37v11 int), (r37v11 int), (r37v11 int) binds: [B:157:0x0306, B:135:0x02ac, B:139:0x02bb, B:375:0x0315] A[DONT_GENERATE, DONT_INLINE]
      0x0315: PHI (r38v4 java.lang.Object[]) = (r38v5 java.lang.Object[]), (r38v7 java.lang.Object[]), (r38v7 java.lang.Object[]), (r38v7 java.lang.Object[]) binds: [B:157:0x0306, B:135:0x02ac, B:139:0x02bb, B:375:0x0315] A[DONT_GENERATE, DONT_INLINE]
      0x0315: PHI (r40v2 int) = (r40v3 int), (r40v5 int), (r40v5 int), (r40v5 int) binds: [B:157:0x0306, B:135:0x02ac, B:139:0x02bb, B:375:0x0315] A[DONT_GENERATE, DONT_INLINE]
      0x0315: PHI (r44v18 cuz) = (r44v19 cuz), (r44v21 cuz), (r44v21 cuz), (r44v21 cuz) binds: [B:157:0x0306, B:135:0x02ac, B:139:0x02bb, B:375:0x0315] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x054e A[PHI: r25
      0x054e: PHI (r25v13 int) = (r25v12 int), (r25v14 int) binds: [B:244:0x0525, B:252:0x054c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x056b A[Catch: all -> 0x06c8, TryCatch #2 {all -> 0x06c8, blocks: (B:45:0x00b7, B:47:0x00bd, B:159:0x0317, B:51:0x00cd, B:53:0x00d3, B:55:0x00d9, B:57:0x00dd, B:60:0x00f2, B:62:0x0102, B:64:0x010d, B:66:0x0113, B:68:0x012e, B:69:0x0130, B:71:0x0140, B:73:0x0146, B:75:0x014a, B:78:0x015b, B:80:0x016b, B:82:0x0176, B:84:0x017c, B:86:0x018c, B:99:0x01d4, B:92:0x019e, B:93:0x01a9, B:95:0x01ba, B:134:0x02a8, B:136:0x02ae, B:138:0x02b2, B:141:0x02bf, B:143:0x02cb, B:145:0x02d8, B:147:0x02de, B:148:0x02e8, B:154:0x02f7, B:155:0x02fa, B:105:0x01fc, B:107:0x0212, B:109:0x0230, B:110:0x0232, B:112:0x023e, B:114:0x0244, B:116:0x0248, B:119:0x0255, B:121:0x0261, B:123:0x026e, B:125:0x0274, B:126:0x027e, B:130:0x028a, B:131:0x028d, B:132:0x0293, B:280:0x05c7, B:282:0x05cd, B:284:0x05d3, B:286:0x05eb, B:288:0x05ef, B:291:0x05fc, B:293:0x060b, B:295:0x0618, B:297:0x061e, B:299:0x062e, B:301:0x0642, B:303:0x064c, B:309:0x0668, B:317:0x069c, B:310:0x0672, B:312:0x0683, B:314:0x068e, B:318:0x06a6, B:166:0x0357, B:168:0x037c, B:169:0x038f, B:171:0x0395, B:173:0x039d, B:177:0x03a9, B:179:0x03b1, B:181:0x03b7, B:183:0x03bb, B:186:0x03c8, B:188:0x03d5, B:190:0x03e2, B:192:0x03e8, B:194:0x0403, B:195:0x0405, B:197:0x0417, B:199:0x041d, B:201:0x0421, B:204:0x0432, B:206:0x0440, B:208:0x044d, B:210:0x0453, B:212:0x0463, B:224:0x04a8, B:218:0x0477, B:219:0x047e, B:220:0x048c, B:258:0x0565, B:260:0x056b, B:262:0x056f, B:265:0x057c, B:267:0x0588, B:269:0x0595, B:271:0x059b, B:272:0x05a5, B:276:0x05b1, B:277:0x05b4, B:230:0x04d5, B:231:0x04e4, B:233:0x04f6, B:234:0x04f8, B:236:0x0504, B:238:0x050a, B:240:0x050e, B:243:0x051b, B:245:0x0527, B:247:0x0534, B:249:0x053a, B:250:0x0544, B:254:0x0550, B:255:0x0553, B:256:0x0559), top: B:348:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05af A[PHI: r25
      0x05af: PHI (r25v7 int) = (r25v6 int), (r25v8 int) binds: [B:266:0x0586, B:274:0x05ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05cd A[Catch: all -> 0x06c8, TryCatch #2 {all -> 0x06c8, blocks: (B:45:0x00b7, B:47:0x00bd, B:159:0x0317, B:51:0x00cd, B:53:0x00d3, B:55:0x00d9, B:57:0x00dd, B:60:0x00f2, B:62:0x0102, B:64:0x010d, B:66:0x0113, B:68:0x012e, B:69:0x0130, B:71:0x0140, B:73:0x0146, B:75:0x014a, B:78:0x015b, B:80:0x016b, B:82:0x0176, B:84:0x017c, B:86:0x018c, B:99:0x01d4, B:92:0x019e, B:93:0x01a9, B:95:0x01ba, B:134:0x02a8, B:136:0x02ae, B:138:0x02b2, B:141:0x02bf, B:143:0x02cb, B:145:0x02d8, B:147:0x02de, B:148:0x02e8, B:154:0x02f7, B:155:0x02fa, B:105:0x01fc, B:107:0x0212, B:109:0x0230, B:110:0x0232, B:112:0x023e, B:114:0x0244, B:116:0x0248, B:119:0x0255, B:121:0x0261, B:123:0x026e, B:125:0x0274, B:126:0x027e, B:130:0x028a, B:131:0x028d, B:132:0x0293, B:280:0x05c7, B:282:0x05cd, B:284:0x05d3, B:286:0x05eb, B:288:0x05ef, B:291:0x05fc, B:293:0x060b, B:295:0x0618, B:297:0x061e, B:299:0x062e, B:301:0x0642, B:303:0x064c, B:309:0x0668, B:317:0x069c, B:310:0x0672, B:312:0x0683, B:314:0x068e, B:318:0x06a6, B:166:0x0357, B:168:0x037c, B:169:0x038f, B:171:0x0395, B:173:0x039d, B:177:0x03a9, B:179:0x03b1, B:181:0x03b7, B:183:0x03bb, B:186:0x03c8, B:188:0x03d5, B:190:0x03e2, B:192:0x03e8, B:194:0x0403, B:195:0x0405, B:197:0x0417, B:199:0x041d, B:201:0x0421, B:204:0x0432, B:206:0x0440, B:208:0x044d, B:210:0x0453, B:212:0x0463, B:224:0x04a8, B:218:0x0477, B:219:0x047e, B:220:0x048c, B:258:0x0565, B:260:0x056b, B:262:0x056f, B:265:0x057c, B:267:0x0588, B:269:0x0595, B:271:0x059b, B:272:0x05a5, B:276:0x05b1, B:277:0x05b4, B:230:0x04d5, B:231:0x04e4, B:233:0x04f6, B:234:0x04f8, B:236:0x0504, B:238:0x050a, B:240:0x050e, B:243:0x051b, B:245:0x0527, B:247:0x0534, B:249:0x053a, B:250:0x0544, B:254:0x0550, B:255:0x0553, B:256:0x0559), top: B:348:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x06d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x05bf A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f() throws Throwable {
        boolean z;
        Set set;
        Object objSubList;
        Object obj;
        boolean z2;
        int i;
        Object[] objArr;
        Set set2;
        int i2;
        Iterator it;
        int i3;
        Object objF;
        Object objF2;
        Object[] objArr2;
        long[] jArr;
        Iterator it2;
        cuz cuzVar;
        int i4;
        Object[] objArr3;
        long[] jArr2;
        int i5;
        long j;
        char c;
        long[] jArr3;
        long[] jArr4;
        int i6;
        boolean z3;
        int i7;
        hum humVar;
        int i8;
        Object[] objArr4;
        int i9;
        int i10;
        Object[] objArr5;
        int i11;
        cuq cuqVar;
        Object[] objArr6;
        cuz cuzVar2;
        HashMap map;
        int i12;
        long j2;
        int i13;
        cuz cuzVar3;
        int i14;
        Object[] objArr7;
        int i15;
        int i16;
        Object[] objArr8;
        Set set3;
        int i17;
        HashMap map2;
        Object objF3;
        Object objF4;
        HashMap map3;
        int i18;
        Object[] objArr9;
        int i19;
        long j3;
        cuz cuzVar4;
        HashMap map4;
        int i20;
        long[] jArr5;
        long[] jArr6;
        iao iaoVar = this;
        synchronized (iaoVar.e) {
            z = iaoVar.c;
        }
        int i21 = 0;
        if (z) {
            return false;
        }
        boolean z4 = 0;
        while (true) {
            AtomicReference atomicReference = iaoVar.b;
            Object obj2 = atomicReference.get();
            if (obj2 == null) {
                set = null;
            } else {
                if (obj2 instanceof Set) {
                    set = (Set) obj2;
                } else {
                    if (!(obj2 instanceof List)) {
                        g();
                        throw new fcta();
                    }
                    List list = (List) obj2;
                    set = (Set) list.get(i21);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    if (iah.a(atomicReference, obj2, objSubList)) {
                        continue;
                    }
                    iaoVar = this;
                    z4 = z4;
                }
                objSubList = null;
                if (iah.a(atomicReference, obj2, objSubList)) {
                }
                iaoVar = this;
                z4 = z4;
            }
            if (set == null) {
                return z4;
            }
            Object obj3 = iaoVar.e;
            synchronized (obj3) {
                try {
                    hum humVar2 = iaoVar.d;
                    Object[] objArr10 = humVar2.a;
                    int i22 = humVar2.b;
                    int i23 = i21;
                    z4 = z4;
                    while (i23 < i22) {
                        ian ianVar = (ian) objArr10[i23];
                        cuz cuzVar5 = ianVar.k;
                        HashMap map5 = ianVar.l;
                        cuz cuzVar6 = ianVar.e;
                        cva cvaVar = ianVar.g;
                        int i24 = i21;
                        if (set instanceof hup) {
                            cvr cvrVar = ((hup) set).a;
                            Object[] objArr11 = cvrVar.b;
                            long[] jArr7 = cvrVar.a;
                            int i25 = 8;
                            int length = jArr7.length - 2;
                            if (length >= 0) {
                                z2 = z4 ? 1 : 0;
                                int i26 = i24;
                                i2 = i26;
                                while (true) {
                                    long j4 = jArr7[i26];
                                    long[] jArr8 = jArr7;
                                    obj = obj3;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i27 = 8 - ((~(i26 - length)) >>> 31);
                                        int i28 = i24;
                                        while (i28 < i27) {
                                            if ((j4 & 255) < 128) {
                                                j2 = j4;
                                                try {
                                                    Object obj4 = objArr11[(i26 << 3) + i28];
                                                    if (obj4 instanceof iax) {
                                                        i13 = i28;
                                                        if (!((iax) obj4).k(2)) {
                                                        }
                                                    } else {
                                                        i13 = i28;
                                                    }
                                                    if (!cuzVar5.h(obj4) || (objF4 = cuzVar5.f(obj4)) == null) {
                                                        i16 = i22;
                                                        i15 = i26;
                                                        objArr7 = objArr11;
                                                        i14 = length;
                                                        objArr8 = objArr10;
                                                        set3 = set;
                                                        cuzVar3 = cuzVar5;
                                                        map2 = map5;
                                                        objF3 = cuzVar6.f(obj4);
                                                        if (objF3 == null) {
                                                            i17 = 8;
                                                        } else if (objF3 instanceof cva) {
                                                            cva cvaVar2 = (cva) objF3;
                                                            Object[] objArr12 = cvaVar2.b;
                                                            long[] jArr9 = cvaVar2.a;
                                                            int length2 = jArr9.length - 2;
                                                            if (length2 >= 0) {
                                                                int i29 = i24;
                                                                while (true) {
                                                                    long j5 = jArr9[i29];
                                                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i30 = 8 - ((~(i29 - length2)) >>> 31);
                                                                        for (int i31 = i24; i31 < i30; i31++) {
                                                                            if ((j5 & 255) < 128) {
                                                                                cvaVar.g(objArr12[(i29 << 3) + i31]);
                                                                                i2 = 1;
                                                                            }
                                                                            j5 >>= 8;
                                                                        }
                                                                        if (i30 != 8) {
                                                                            i17 = 8;
                                                                            break;
                                                                        }
                                                                    }
                                                                    if (i29 == length2) {
                                                                        break;
                                                                    }
                                                                    i29++;
                                                                }
                                                                i17 = 8;
                                                            }
                                                        } else {
                                                            cvaVar.g(objF3);
                                                            i17 = 8;
                                                            i2 = 1;
                                                        }
                                                    } else {
                                                        if (objF4 instanceof cva) {
                                                            cva cvaVar3 = (cva) objF4;
                                                            Object[] objArr13 = cvaVar3.b;
                                                            long[] jArr10 = cvaVar3.a;
                                                            int length3 = jArr10.length - 2;
                                                            if (length3 >= 0) {
                                                                objArr8 = objArr10;
                                                                set3 = set;
                                                                int i32 = i24;
                                                                while (true) {
                                                                    long j6 = jArr10[i32];
                                                                    i16 = i22;
                                                                    i15 = i26;
                                                                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i33 = 8 - ((~(i32 - length3)) >>> 31);
                                                                        int i34 = i24;
                                                                        while (i34 < i33) {
                                                                            if ((j6 & 255) < 128) {
                                                                                i18 = i34;
                                                                                hnu hnuVar = (hnu) objArr13[(i32 << 3) + i34];
                                                                                hnuVar.getClass();
                                                                                objArr9 = objArr11;
                                                                                Object obj5 = map5.get(hnuVar);
                                                                                hrn hrnVarC = hnuVar.c();
                                                                                if (hrnVarC == null) {
                                                                                    hrnVarC = hsi.a;
                                                                                }
                                                                                j3 = j6;
                                                                                if (hrnVarC.a(hnuVar.f().e, obj5)) {
                                                                                    i19 = length;
                                                                                    cuzVar4 = cuzVar5;
                                                                                    map4 = map5;
                                                                                    ianVar.h.n(hnuVar);
                                                                                } else {
                                                                                    Object objF5 = cuzVar6.f(hnuVar);
                                                                                    if (objF5 != null) {
                                                                                        if (objF5 instanceof cva) {
                                                                                            cva cvaVar4 = (cva) objF5;
                                                                                            Object[] objArr14 = cvaVar4.b;
                                                                                            long[] jArr11 = cvaVar4.a;
                                                                                            int length4 = jArr11.length - 2;
                                                                                            if (length4 >= 0) {
                                                                                                i19 = length;
                                                                                                int i35 = i24;
                                                                                                while (true) {
                                                                                                    long j7 = jArr11[i35];
                                                                                                    cuzVar4 = cuzVar5;
                                                                                                    map4 = map5;
                                                                                                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                                        int i36 = 8 - ((~(i35 - length4)) >>> 31);
                                                                                                        int i37 = i24;
                                                                                                        while (i37 < i36) {
                                                                                                            if ((j7 & 255) < 128) {
                                                                                                                jArr6 = jArr11;
                                                                                                                cvaVar.g(objArr14[(i35 << 3) + i37]);
                                                                                                                i2 = 1;
                                                                                                            } else {
                                                                                                                jArr6 = jArr11;
                                                                                                            }
                                                                                                            j7 >>= i25;
                                                                                                            i37++;
                                                                                                            jArr11 = jArr6;
                                                                                                        }
                                                                                                        jArr5 = jArr11;
                                                                                                        i20 = i25;
                                                                                                        if (i36 != i20) {
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        jArr5 = jArr11;
                                                                                                    }
                                                                                                    if (i35 == length4) {
                                                                                                        break;
                                                                                                    }
                                                                                                    i35++;
                                                                                                    cuzVar5 = cuzVar4;
                                                                                                    map5 = map4;
                                                                                                    jArr11 = jArr5;
                                                                                                    i25 = 8;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            i19 = length;
                                                                                            cuzVar4 = cuzVar5;
                                                                                            map4 = map5;
                                                                                            cvaVar.g(objF5);
                                                                                            i20 = 8;
                                                                                            i2 = 1;
                                                                                        }
                                                                                        j6 = j3 >> i20;
                                                                                        i25 = i20;
                                                                                        i34 = i18 + 1;
                                                                                        objArr11 = objArr9;
                                                                                        length = i19;
                                                                                        cuzVar5 = cuzVar4;
                                                                                        map5 = map4;
                                                                                    }
                                                                                    i19 = length;
                                                                                }
                                                                                i20 = 8;
                                                                                j6 = j3 >> i20;
                                                                                i25 = i20;
                                                                                i34 = i18 + 1;
                                                                                objArr11 = objArr9;
                                                                                length = i19;
                                                                                cuzVar5 = cuzVar4;
                                                                                map5 = map4;
                                                                            } else {
                                                                                i18 = i34;
                                                                                objArr9 = objArr11;
                                                                                i19 = length;
                                                                                j3 = j6;
                                                                            }
                                                                            cuzVar4 = cuzVar5;
                                                                            map4 = map5;
                                                                            i20 = 8;
                                                                            j6 = j3 >> i20;
                                                                            i25 = i20;
                                                                            i34 = i18 + 1;
                                                                            objArr11 = objArr9;
                                                                            length = i19;
                                                                            cuzVar5 = cuzVar4;
                                                                            map5 = map4;
                                                                        }
                                                                        objArr7 = objArr11;
                                                                        i14 = length;
                                                                        cuzVar3 = cuzVar5;
                                                                        map3 = map5;
                                                                        if (i33 != i25) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        objArr7 = objArr11;
                                                                        i14 = length;
                                                                        cuzVar3 = cuzVar5;
                                                                        map3 = map5;
                                                                    }
                                                                    if (i32 == length3) {
                                                                        break;
                                                                    }
                                                                    i32++;
                                                                    i22 = i16;
                                                                    i26 = i15;
                                                                    objArr11 = objArr7;
                                                                    length = i14;
                                                                    cuzVar5 = cuzVar3;
                                                                    map5 = map3;
                                                                    i25 = 8;
                                                                }
                                                                map2 = map3;
                                                            }
                                                        } else {
                                                            i16 = i22;
                                                            i15 = i26;
                                                            objArr7 = objArr11;
                                                            i14 = length;
                                                            objArr8 = objArr10;
                                                            set3 = set;
                                                            cuzVar3 = cuzVar5;
                                                            hnu hnuVar2 = (hnu) objF4;
                                                            map2 = map5;
                                                            Object obj6 = map2.get(hnuVar2);
                                                            hrn hrnVarC2 = hnuVar2.c();
                                                            if (hrnVarC2 == null) {
                                                                hrnVarC2 = hsi.a;
                                                            }
                                                            if (hrnVarC2.a(hnuVar2.f().e, obj6)) {
                                                                ianVar.h.n(hnuVar2);
                                                            } else {
                                                                Object objF6 = cuzVar6.f(hnuVar2);
                                                                if (objF6 != null) {
                                                                    if (objF6 instanceof cva) {
                                                                        cva cvaVar5 = (cva) objF6;
                                                                        Object[] objArr15 = cvaVar5.b;
                                                                        long[] jArr12 = cvaVar5.a;
                                                                        int length5 = jArr12.length - 2;
                                                                        if (length5 >= 0) {
                                                                            int i38 = i24;
                                                                            while (true) {
                                                                                long j8 = jArr12[i38];
                                                                                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                    int i39 = 8 - ((~(i38 - length5)) >>> 31);
                                                                                    for (int i40 = i24; i40 < i39; i40++) {
                                                                                        if ((j8 & 255) < 128) {
                                                                                            cvaVar.g(objArr15[(i38 << 3) + i40]);
                                                                                            i2 = 1;
                                                                                        }
                                                                                        j8 >>= 8;
                                                                                    }
                                                                                    if (i39 != 8) {
                                                                                        break;
                                                                                    }
                                                                                    if (i38 == length5) {
                                                                                        break;
                                                                                    }
                                                                                    i38++;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        cvaVar.g(objF6);
                                                                        i2 = 1;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        objF3 = cuzVar6.f(obj4);
                                                        if (objF3 == null) {
                                                        }
                                                    }
                                                    j4 = j2 >> i17;
                                                    map5 = map2;
                                                    i28 = i13 + 1;
                                                    i25 = i17;
                                                    set = set3;
                                                    objArr10 = objArr8;
                                                    i22 = i16;
                                                    i26 = i15;
                                                    objArr11 = objArr7;
                                                    length = i14;
                                                    cuzVar5 = cuzVar3;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    throw th;
                                                }
                                            } else {
                                                j2 = j4;
                                                i13 = i28;
                                            }
                                            i16 = i22;
                                            i15 = i26;
                                            objArr7 = objArr11;
                                            i14 = length;
                                            objArr8 = objArr10;
                                            set3 = set;
                                            cuzVar3 = cuzVar5;
                                            map2 = map5;
                                            i17 = 8;
                                            j4 = j2 >> i17;
                                            map5 = map2;
                                            i28 = i13 + 1;
                                            i25 = i17;
                                            set = set3;
                                            objArr10 = objArr8;
                                            i22 = i16;
                                            i26 = i15;
                                            objArr11 = objArr7;
                                            length = i14;
                                            cuzVar5 = cuzVar3;
                                        }
                                        i = i22;
                                        int i41 = i26;
                                        objArr6 = objArr11;
                                        int i42 = length;
                                        objArr = objArr10;
                                        set2 = set;
                                        cuzVar2 = cuzVar5;
                                        map = map5;
                                        if (i27 != i25) {
                                            break;
                                        }
                                        i12 = i41;
                                        length = i42;
                                    } else {
                                        i = i22;
                                        objArr6 = objArr11;
                                        objArr = objArr10;
                                        set2 = set;
                                        cuzVar2 = cuzVar5;
                                        map = map5;
                                        i12 = i26;
                                    }
                                    if (i12 == length) {
                                        break;
                                    }
                                    i26 = i12 + 1;
                                    map5 = map;
                                    obj3 = obj;
                                    jArr7 = jArr8;
                                    set = set2;
                                    objArr10 = objArr;
                                    i22 = i;
                                    objArr11 = objArr6;
                                    cuzVar5 = cuzVar2;
                                    i25 = 8;
                                }
                            } else {
                                z3 = z4 ? 1 : 0;
                                obj = obj3;
                                i = i22;
                                objArr = objArr10;
                                set2 = set;
                                i6 = i23;
                                i2 = i24;
                                hum humVar3 = ianVar.h;
                                i7 = humVar3.b;
                                if (i7 == 0) {
                                    Object[] objArr16 = humVar3.a;
                                    int i43 = i24;
                                    while (i43 < i7) {
                                        hnu hnuVar3 = (hnu) objArr16[i43];
                                        cuz cuzVar7 = ianVar.f;
                                        int iA = ial.a(hzt.b().v());
                                        Object objF7 = cuzVar6.f(hnuVar3);
                                        if (objF7 == null) {
                                            humVar = humVar3;
                                            i8 = i7;
                                            objArr4 = objArr16;
                                            i9 = i43;
                                        } else if (objF7 instanceof cva) {
                                            cva cvaVar6 = (cva) objF7;
                                            Object[] objArr17 = cvaVar6.b;
                                            long[] jArr13 = cvaVar6.a;
                                            int length6 = jArr13.length - 2;
                                            if (length6 >= 0) {
                                                int i44 = i24;
                                                while (true) {
                                                    long j9 = jArr13[i44];
                                                    humVar = humVar3;
                                                    i8 = i7;
                                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i45 = 8 - ((~(i44 - length6)) >>> 31);
                                                        int i46 = i24;
                                                        while (i46 < i45) {
                                                            if ((j9 & 255) < 128) {
                                                                i10 = i46;
                                                                Object obj7 = objArr17[(i44 << 3) + i46];
                                                                cuq cuqVar2 = (cuq) cuzVar7.f(obj7);
                                                                if (cuqVar2 == null) {
                                                                    objArr5 = objArr16;
                                                                    i11 = i43;
                                                                    cuqVar = new cuq((byte[]) null);
                                                                    cuzVar7.e(obj7, cuqVar);
                                                                } else {
                                                                    objArr5 = objArr16;
                                                                    i11 = i43;
                                                                    cuqVar = cuqVar2;
                                                                }
                                                                ianVar.a(hnuVar3, iA, obj7, cuqVar);
                                                            } else {
                                                                i10 = i46;
                                                                objArr5 = objArr16;
                                                                i11 = i43;
                                                            }
                                                            j9 >>= 8;
                                                            i46 = i10 + 1;
                                                            objArr16 = objArr5;
                                                            i43 = i11;
                                                        }
                                                        objArr4 = objArr16;
                                                        i9 = i43;
                                                        if (i45 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr4 = objArr16;
                                                        i9 = i43;
                                                    }
                                                    if (i44 == length6) {
                                                        break;
                                                    }
                                                    i44++;
                                                    humVar3 = humVar;
                                                    i7 = i8;
                                                    objArr16 = objArr4;
                                                    i43 = i9;
                                                }
                                            }
                                        } else {
                                            humVar = humVar3;
                                            i8 = i7;
                                            objArr4 = objArr16;
                                            i9 = i43;
                                            cuq cuqVar3 = (cuq) cuzVar7.f(objF7);
                                            if (cuqVar3 == null) {
                                                cuqVar3 = new cuq((byte[]) null);
                                                cuzVar7.e(objF7, cuqVar3);
                                            }
                                            ianVar.a(hnuVar3, iA, objF7, cuqVar3);
                                        }
                                        i43 = i9 + 1;
                                        humVar3 = humVar;
                                        i7 = i8;
                                        objArr16 = objArr4;
                                    }
                                    humVar3.g();
                                }
                                i23 = i6 + 1;
                                i21 = i24;
                                obj3 = obj;
                                set = set2;
                                objArr10 = objArr;
                                i22 = i;
                                z4 = (i2 == 0 || z3) ? 1 : i24;
                            }
                        } else {
                            z2 = z4 ? 1 : 0;
                            obj = obj3;
                            i = i22;
                            objArr = objArr10;
                            set2 = set;
                            cuz cuzVar8 = cuzVar5;
                            Iterator it3 = set2.iterator();
                            i2 = i24;
                            while (it3.hasNext()) {
                                Object next = it3.next();
                                if (!(next instanceof iax) || ((iax) next).k(2)) {
                                    cuz cuzVar9 = cuzVar8;
                                    if (!cuzVar9.h(next) || (objF2 = cuzVar9.f(next)) == null) {
                                        it = it3;
                                        cuzVar8 = cuzVar9;
                                        i3 = i23;
                                        objF = cuzVar6.f(next);
                                        if (objF != null) {
                                            if (objF instanceof cva) {
                                                cva cvaVar7 = (cva) objF;
                                                Object[] objArr18 = cvaVar7.b;
                                                long[] jArr14 = cvaVar7.a;
                                                int length7 = jArr14.length - 2;
                                                if (length7 >= 0) {
                                                    int i47 = i24;
                                                    while (true) {
                                                        long j10 = jArr14[i47];
                                                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i48 = 8 - ((~(i47 - length7)) >>> 31);
                                                            for (int i49 = i24; i49 < i48; i49++) {
                                                                if ((j10 & 255) < 128) {
                                                                    cvaVar.g(objArr18[(i47 << 3) + i49]);
                                                                    i2 = 1;
                                                                }
                                                                j10 >>= 8;
                                                            }
                                                            if (i48 != 8) {
                                                                break;
                                                            }
                                                            if (i47 == length7) {
                                                                break;
                                                            }
                                                            i47++;
                                                        }
                                                    }
                                                }
                                            } else {
                                                cvaVar.g(objF);
                                                it3 = it;
                                                i23 = i3;
                                                i2 = 1;
                                            }
                                        }
                                        it3 = it;
                                        i23 = i3;
                                    } else {
                                        if (objF2 instanceof cva) {
                                            cva cvaVar8 = (cva) objF2;
                                            Object[] objArr19 = cvaVar8.b;
                                            long[] jArr15 = cvaVar8.a;
                                            int length8 = jArr15.length - 2;
                                            if (length8 >= 0) {
                                                int i50 = i24;
                                                while (true) {
                                                    long j11 = jArr15[i50];
                                                    long[] jArr16 = jArr15;
                                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i51 = 8 - ((~(i50 - length8)) >>> 31);
                                                        int i52 = i24;
                                                        while (i52 < i51) {
                                                            if ((j11 & 255) < 128) {
                                                                it2 = it3;
                                                                hnu hnuVar4 = (hnu) objArr19[(i50 << 3) + i52];
                                                                hnuVar4.getClass();
                                                                cuzVar = cuzVar9;
                                                                Object obj8 = map5.get(hnuVar4);
                                                                hrn hrnVarC3 = hnuVar4.c();
                                                                if (hrnVarC3 == null) {
                                                                    hrnVarC3 = hsi.a;
                                                                }
                                                                i4 = i52;
                                                                hrn hrnVar = hrnVarC3;
                                                                objArr3 = objArr19;
                                                                if (hrnVar.a(hnuVar4.f().e, obj8)) {
                                                                    jArr2 = jArr16;
                                                                    i5 = i23;
                                                                    j = j11;
                                                                    ianVar.h.n(hnuVar4);
                                                                } else {
                                                                    Object objF8 = cuzVar6.f(hnuVar4);
                                                                    if (objF8 != null) {
                                                                        if (objF8 instanceof cva) {
                                                                            cva cvaVar9 = (cva) objF8;
                                                                            Object[] objArr20 = cvaVar9.b;
                                                                            long[] jArr17 = cvaVar9.a;
                                                                            int length9 = jArr17.length - 2;
                                                                            if (length9 >= 0) {
                                                                                jArr2 = jArr16;
                                                                                i5 = i23;
                                                                                int i53 = i24;
                                                                                while (true) {
                                                                                    long j12 = jArr17[i53];
                                                                                    j = j11;
                                                                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                        int i54 = 8 - ((~(i53 - length9)) >>> 31);
                                                                                        int i55 = i24;
                                                                                        while (i55 < i54) {
                                                                                            if ((j12 & 255) < 128) {
                                                                                                jArr4 = jArr17;
                                                                                                cvaVar.g(objArr20[(i53 << 3) + i55]);
                                                                                                i2 = 1;
                                                                                            } else {
                                                                                                jArr4 = jArr17;
                                                                                            }
                                                                                            j12 >>= 8;
                                                                                            i55++;
                                                                                            jArr17 = jArr4;
                                                                                        }
                                                                                        jArr3 = jArr17;
                                                                                        if (i54 != 8) {
                                                                                            c = '\b';
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        jArr3 = jArr17;
                                                                                    }
                                                                                    if (i53 == length9) {
                                                                                        break;
                                                                                    }
                                                                                    i53++;
                                                                                    jArr17 = jArr3;
                                                                                    j11 = j;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            jArr2 = jArr16;
                                                                            i5 = i23;
                                                                            j = j11;
                                                                            cvaVar.g(objF8);
                                                                            c = '\b';
                                                                            i2 = 1;
                                                                        }
                                                                    }
                                                                    j11 = j >> c;
                                                                    i52 = i4 + 1;
                                                                    objArr19 = objArr3;
                                                                    it3 = it2;
                                                                    i23 = i5;
                                                                    jArr16 = jArr2;
                                                                    cuzVar9 = cuzVar;
                                                                }
                                                                c = '\b';
                                                                j11 = j >> c;
                                                                i52 = i4 + 1;
                                                                objArr19 = objArr3;
                                                                it3 = it2;
                                                                i23 = i5;
                                                                jArr16 = jArr2;
                                                                cuzVar9 = cuzVar;
                                                            } else {
                                                                it2 = it3;
                                                                cuzVar = cuzVar9;
                                                                i4 = i52;
                                                                objArr3 = objArr19;
                                                            }
                                                            jArr2 = jArr16;
                                                            i5 = i23;
                                                            j = j11;
                                                            c = '\b';
                                                            j11 = j >> c;
                                                            i52 = i4 + 1;
                                                            objArr19 = objArr3;
                                                            it3 = it2;
                                                            i23 = i5;
                                                            jArr16 = jArr2;
                                                            cuzVar9 = cuzVar;
                                                        }
                                                        it = it3;
                                                        cuzVar8 = cuzVar9;
                                                        objArr2 = objArr19;
                                                        jArr = jArr16;
                                                        i3 = i23;
                                                        if (i51 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        it = it3;
                                                        cuzVar8 = cuzVar9;
                                                        objArr2 = objArr19;
                                                        jArr = jArr16;
                                                        i3 = i23;
                                                    }
                                                    if (i50 == length8) {
                                                        break;
                                                    }
                                                    i50++;
                                                    objArr19 = objArr2;
                                                    it3 = it;
                                                    i23 = i3;
                                                    jArr15 = jArr;
                                                    cuzVar9 = cuzVar8;
                                                }
                                            }
                                        } else {
                                            it = it3;
                                            cuzVar8 = cuzVar9;
                                            i3 = i23;
                                            hnu hnuVar5 = (hnu) objF2;
                                            Object obj9 = map5.get(hnuVar5);
                                            hrn hrnVarC4 = hnuVar5.c();
                                            if (hrnVarC4 == null) {
                                                hrnVarC4 = hsi.a;
                                            }
                                            if (hrnVarC4.a(hnuVar5.f().e, obj9)) {
                                                ianVar.h.n(hnuVar5);
                                            } else {
                                                Object objF9 = cuzVar6.f(hnuVar5);
                                                if (objF9 != null) {
                                                    if (objF9 instanceof cva) {
                                                        cva cvaVar10 = (cva) objF9;
                                                        Object[] objArr21 = cvaVar10.b;
                                                        long[] jArr18 = cvaVar10.a;
                                                        int length10 = jArr18.length - 2;
                                                        if (length10 >= 0) {
                                                            int i56 = i24;
                                                            while (true) {
                                                                long j13 = jArr18[i56];
                                                                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                    int i57 = 8 - ((~(i56 - length10)) >>> 31);
                                                                    for (int i58 = i24; i58 < i57; i58++) {
                                                                        if ((j13 & 255) < 128) {
                                                                            cvaVar.g(objArr21[(i56 << 3) + i58]);
                                                                            i2 = 1;
                                                                        }
                                                                        j13 >>= 8;
                                                                    }
                                                                    if (i57 != 8) {
                                                                        break;
                                                                    }
                                                                    if (i56 == length10) {
                                                                        break;
                                                                    }
                                                                    i56++;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        cvaVar.g(objF9);
                                                        i2 = 1;
                                                    }
                                                }
                                            }
                                        }
                                        objF = cuzVar6.f(next);
                                        if (objF != null) {
                                        }
                                        it3 = it;
                                        i23 = i3;
                                    }
                                }
                            }
                        }
                        i6 = i23;
                        z3 = z2;
                        hum humVar32 = ianVar.h;
                        i7 = humVar32.b;
                        if (i7 == 0) {
                        }
                        i23 = i6 + 1;
                        i21 = i24;
                        obj3 = obj;
                        set = set2;
                        objArr10 = objArr;
                        i22 = i;
                        z4 = (i2 == 0 || z3) ? 1 : i24;
                    }
                    boolean z5 = z4 ? 1 : 0;
                    iaoVar = this;
                    z4 = z4;
                } catch (Throwable th2) {
                    th = th2;
                    obj = obj3;
                }
            }
        }
    }
}
