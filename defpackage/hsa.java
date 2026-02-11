package defpackage;

import androidx.car.app.model.Alert;
import java.util.Collection;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
final class hsa extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    final /* synthetic */ fdae g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hsa(fdae fdaeVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((hsa) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:78:0x016c) to fix multi-entry loop: BACK_EDGE: B:78:0x016c -> B:23:0x0095 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:105:0x0095 */
    /* JADX DEBUG: Incorrect finally slice size: {[MOVE, CHECK_CAST] complete}, expected: {[MOVE] complete} */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fc, code lost:
    
        if (r3 != 8) goto L108;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:34:0x00d3, B:45:0x00fe], limit reached: 110 */
    /* JADX WARN: Path cross not found for [B:56:0x0121, B:77:0x016a], limit reached: 110 */
    /* JADX WARN: Path cross not found for [B:77:0x016a, B:56:0x0121], limit reached: 110 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x011f A[EDGE_INSN: B:106:0x011f->B:55:0x011f BREAK  A[LOOP:0: B:27:0x00ac->B:79:0x0171], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9 A[Catch: all -> 0x0045, PHI: r2 r5 r6 r7 r8 r9 r10 r11
      0x00a9: PHI (r2v8 java.lang.Object) = (r2v12 java.lang.Object), (r2v15 java.lang.Object) binds: [B:24:0x00a7, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r5v1 int) = (r5v14 int), (r5v0 int) binds: [B:24:0x00a7, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r6v5 java.lang.Object) = (r6v18 java.lang.Object), (r6v21 java.lang.Object) binds: [B:24:0x00a7, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r7v1 fdoa) = (r7v9 fdoa), (r7v10 fdoa) binds: [B:24:0x00a7, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r8v1 fdap) = (r8v9 fdap), (r8v10 fdap) binds: [B:24:0x00a7, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r9v1 cva) = (r9v9 cva), (r9v10 cva) binds: [B:24:0x00a7, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r10v2 fdpm) = (r10v3 fdpm), (r10v8 fdpm) binds: [B:24:0x00a7, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r11v2 java.lang.Object) = (r11v7 java.lang.Object), (r11v8 java.lang.Object) binds: [B:24:0x00a7, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x0045, blocks: (B:11:0x0041, B:23:0x0095, B:25:0x00a9, B:64:0x014b, B:75:0x0166, B:76:0x0169, B:8:0x002c, B:16:0x006c, B:20:0x007d, B:87:0x0183, B:88:0x0186, B:17:0x0072, B:19:0x007a, B:84:0x017e, B:85:0x0181, B:18:0x0076), top: B:96:0x0009, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0121 A[Catch: all -> 0x0178, TRY_LEAVE, TryCatch #4 {all -> 0x0178, blocks: (B:40:0x00ee, B:53:0x0112, B:56:0x0121, B:60:0x0138, B:62:0x0141, B:43:0x00f7, B:46:0x0100), top: B:97:0x00ee }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0171 A[LOOP:0: B:27:0x00ac->B:79:0x0171, LOOP_END] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objI;
        fdpm fdpmVar;
        final cva cvaVar;
        fdap fdapVar;
        final fdoa fdoaVarA;
        Object obj2;
        Object objI2;
        Set set;
        int i;
        Object obj3;
        hzg hzgVarH;
        fcyl fcylVar = fcyl.a;
        int i2 = this.f;
        int i3 = 2;
        int i4 = 0;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                fdpmVar = (fdpm) this.h;
                cvaVar = new cva((byte[]) null);
                fdapVar = new fdap() { // from class: hry
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj4) {
                        if (obj4 instanceof iax) {
                            ((iax) obj4).j(4);
                        }
                        cvaVar.g(obj4);
                        return fctx.a;
                    }
                };
                fdoaVarA = fdod.a(Alert.DURATION_SHOW_INDEFINITELY, 0, 6);
                objI = hzf.i(new fdat() { // from class: hrz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj4, Object obj5) {
                        Set set2 = (Set) obj4;
                        if (set2 instanceof hup) {
                            cvr cvrVar = ((hup) set2).a;
                            Object[] objArr = cvrVar.b;
                            long[] jArr = cvrVar.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i5 = 0;
                                loop0: while (true) {
                                    long j = jArr[i5];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i5 == length) {
                                            break;
                                        }
                                        i5++;
                                    } else {
                                        int i6 = i5 - length;
                                        int i7 = 0;
                                        while (true) {
                                            int i8 = 8 - ((~i6) >>> 31);
                                            if (i7 >= i8) {
                                                if (i8 != 8) {
                                                    break;
                                                }
                                            } else {
                                                if ((255 & j) < 128) {
                                                    Object obj6 = objArr[(i5 << 3) + i7];
                                                    if (!(obj6 instanceof iax) || ((iax) obj6).k(4)) {
                                                        break loop0;
                                                    }
                                                }
                                                j >>= 8;
                                                i7++;
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            for (Object obj7 : set2) {
                                if (!(obj7 instanceof iax) || ((iax) obj7).k(4)) {
                                    fdoaVarA.b(set2);
                                }
                            }
                        }
                        return fctx.a;
                    }
                });
                hzg hzgVarH2 = hzf.h(fdapVar);
                fdae fdaeVar = this.g;
                try {
                    hzg hzgVarW = hzgVarH2.w();
                    try {
                        Object objInvoke = fdaeVar.invoke();
                        hzgVarH2.d();
                        this.h = fdpmVar;
                        this.a = cvaVar;
                        this.b = fdapVar;
                        this.c = fdoaVarA;
                        this.d = objI;
                        this.e = objInvoke;
                        this.f = 1;
                        if (fdpmVar.fO(objInvoke, this) != fcylVar) {
                            obj2 = objInvoke;
                        }
                        return fcylVar;
                    } finally {
                        hzg.E(hzgVarW);
                    }
                } finally {
                    hzgVarH2.d();
                }
            }
            if (i2 == 1) {
                obj2 = this.e;
                objI = this.d;
                Object obj4 = this.c;
                Object obj5 = this.b;
                Object obj6 = this.a;
                fdpmVar = (fdpm) this.h;
                fdoaVarA = obj4;
                fdapVar = obj5;
                cvaVar = obj6;
            } else if (i2 != 2) {
                obj2 = this.e;
                objI = this.d;
                Object obj7 = this.c;
                Object obj8 = this.b;
                Object obj9 = this.a;
                fdpmVar = (fdpm) this.h;
                fdoaVarA = obj7;
                fdapVar = obj8;
                cvaVar = obj9;
            } else {
                obj2 = this.e;
                objI = this.d;
                Object obj10 = this.c;
                Object obj11 = this.b;
                Object obj12 = this.a;
                fdpmVar = (fdpm) this.h;
                fctl.b(obj);
                objI2 = obj;
                fdoaVarA = obj10;
                fdapVar = obj11;
                cvaVar = obj12;
                set = (Set) objI2;
                i = i4;
                while (true) {
                    if (i != 0) {
                        try {
                            Object[] objArr = cvaVar.b;
                            long[] jArr = cvaVar.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i5 = i4;
                                while (true) {
                                    long j = jArr[i5];
                                    obj3 = objI;
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i6 = i5 - length;
                                        long j2 = j;
                                        int i7 = 0;
                                        while (true) {
                                            int i8 = 8 - ((~i6) >>> 31);
                                            if (i7 >= i8) {
                                                break;
                                            }
                                            if ((j2 & 255) < 128) {
                                                try {
                                                    if (set.contains(objArr[(i5 << 3) + i7])) {
                                                        break;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    objI = obj3;
                                                    ((hze) objI).a();
                                                    throw th;
                                                }
                                            }
                                            j2 >>= 8;
                                            i7++;
                                        }
                                    }
                                    if (i5 == length) {
                                        break;
                                    }
                                    i5++;
                                    objI = obj3;
                                }
                            } else {
                                obj3 = objI;
                            }
                            i = 0;
                            set = (Set) fdog.a(fdoaVarA.m());
                            if (set == null) {
                                break;
                            }
                            objI = obj3;
                            i4 = 0;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        obj3 = objI;
                    }
                    i = 1;
                    set = (Set) fdog.a(fdoaVarA.m());
                    if (set == null) {
                    }
                }
                if (i != 0) {
                    try {
                        cvaVar.a();
                        hzgVarH = hzf.h(fdapVar);
                        fdae fdaeVar2 = this.g;
                        try {
                            Object objInvoke2 = fdaeVar2.invoke();
                            hzgVarH.d();
                            if (!fdbq.f(objInvoke2, obj2)) {
                                this.h = fdpmVar;
                                this.a = cvaVar;
                                this.b = fdapVar;
                                this.c = fdoaVarA;
                                objI = obj3;
                                this.d = objI;
                                this.e = objInvoke2;
                                this.f = 3;
                                if (fdpmVar.fO(objInvoke2, this) != fcylVar) {
                                    obj2 = objInvoke2;
                                    i3 = 2;
                                    i4 = 0;
                                }
                                return fcylVar;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            th = th5;
                            throw th;
                        }
                    }
                    hzg hzgVarW2 = hzgVarH.w();
                }
                objI = obj3;
                i3 = 2;
                i4 = 0;
            }
            fctl.b(obj);
            this.h = fdpmVar;
            this.a = cvaVar;
            this.b = fdapVar;
            this.c = fdoaVarA;
            this.d = objI;
            this.e = obj2;
            this.f = i3;
            objI2 = fdoaVarA.i(this);
            fdoaVarA = fdoaVarA;
            fdapVar = fdapVar;
            cvaVar = cvaVar;
            if (objI2 != fcylVar) {
                set = (Set) objI2;
                i = i4;
                while (true) {
                    if (i != 0) {
                    }
                    i = 1;
                    set = (Set) fdog.a(fdoaVarA.m());
                    if (set == null) {
                    }
                    objI = obj3;
                    i4 = 0;
                }
                if (i != 0) {
                }
                objI = obj3;
                i3 = 2;
                i4 = 0;
                this.h = fdpmVar;
                this.a = cvaVar;
                this.b = fdapVar;
                this.c = fdoaVarA;
                this.d = objI;
                this.e = obj2;
                this.f = i3;
                objI2 = fdoaVarA.i(this);
                fdoaVarA = fdoaVarA;
                fdapVar = fdapVar;
                cvaVar = cvaVar;
                if (objI2 != fcylVar) {
                }
            }
            return fcylVar;
        } catch (Throwable th6) {
            th = th6;
            ((hze) objI).a();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        hsa hsaVar = new hsa(this.g, fcxyVar);
        hsaVar.h = obj;
        return hsaVar;
    }
}
