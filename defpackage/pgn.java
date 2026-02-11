package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pgn {
    public static final /* synthetic */ int f = 0;
    private static final String[] g = {"INSERT", "UPDATE", "DELETE"};
    public final pex a;
    public final boolean b;
    public final pee c;
    public final peg d;
    private final Map h;
    private final Map i;
    private final fdap j;
    private final String[] l;
    private final AtomicBoolean m = new AtomicBoolean(false);
    public fdae e = new fdae() { // from class: pfx
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            int i = pgn.f;
            return true;
        }
    };
    private final Map k = new LinkedHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pgn(pex pexVar, Map map, Map map2, String[] strArr, boolean z, fdap fdapVar) {
        String lowerCase;
        this.a = pexVar;
        this.h = map;
        this.i = map2;
        this.b = z;
        this.j = fdapVar;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String lowerCase2 = strArr[i].toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            this.k.put(lowerCase2, Integer.valueOf(i));
            String str = (String) this.h.get(strArr[i]);
            if (str != null) {
                lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.l = strArr2;
        for (Map.Entry entry : this.h.entrySet()) {
            String lowerCase3 = ((String) entry.getValue()).toLowerCase(Locale.ROOT);
            lowerCase3.getClass();
            if (this.k.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(Locale.ROOT);
                lowerCase4.getClass();
                Map map3 = this.k;
                map3.put(lowerCase4, fcwa.e(map3, lowerCase3));
            }
        }
        this.c = new pee(this.l.length);
        this.d = new peg(this.l.length);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(pei peiVar, fcxy fcxyVar) throws Throwable {
        pfz pfzVar;
        if (fcxyVar instanceof pfz) {
            pfzVar = (pfz) fcxyVar;
            int i = pfzVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                pfzVar.d = i - Integer.MIN_VALUE;
            } else {
                pfzVar = new pfz(this, fcxyVar);
            }
        }
        Object objA = pfzVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = pfzVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            fdap fdapVar = new fdap() { // from class: pfw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    pjl pjlVar = (pjl) obj;
                    int i3 = pgn.f;
                    pjlVar.getClass();
                    fcxk fcxkVar = new fcxk();
                    while (pjlVar.j()) {
                        fcxkVar.add(Integer.valueOf((int) pjlVar.b(0)));
                    }
                    return fcwm.a(fcxkVar);
                }
            };
            pfzVar.a = peiVar;
            pfzVar.d = 1;
            objA = peiVar.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1", fdapVar, pfzVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set set = (Set) pfzVar.a;
            fctl.b(objA);
            return set;
        }
        peiVar = (pei) pfzVar.a;
        fctl.b(objA);
        Set set2 = (Set) objA;
        if (!set2.isEmpty()) {
            pfzVar.a = set2;
            pfzVar.d = 2;
            if (pfv.a(peiVar, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", pfzVar) == fcylVar) {
                return fcylVar;
            }
        }
        return set2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        pge pgeVar;
        pgp pgpVar;
        Object objC;
        int[] iArr;
        if (fcxyVar instanceof pge) {
            pgeVar = (pge) fcxyVar;
            int i = pgeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                pgeVar.c = i - Integer.MIN_VALUE;
            } else {
                pgeVar = new pge(this, fcxyVar);
            }
        }
        Object objW = pgeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = pgeVar.c;
        if (i2 == 0) {
            fctl.b(objW);
            pex pexVar = this.a;
            pgp pgpVar2 = pexVar.h;
            if (!pgpVar2.b()) {
                return fcvq.a;
            }
            try {
                if (!this.m.compareAndSet(true, false)) {
                    fcvq fcvqVar = fcvq.a;
                    pgpVar2.a();
                    return fcvqVar;
                }
                if (!((Boolean) this.e.invoke()).booleanValue()) {
                    fcvq fcvqVar2 = fcvq.a;
                    pgpVar2.a();
                    return fcvqVar2;
                }
                pgg pggVar = new pgg(this, null);
                pgeVar.d = pgpVar2;
                pgeVar.c = 1;
                objW = pexVar.w(pggVar, pgeVar);
                if (objW == fcylVar) {
                    return fcylVar;
                }
                pgpVar = pgpVar2;
            } catch (Throwable th) {
                th = th;
                pgpVar = pgpVar2;
                pgpVar.a();
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pgpVar = pgeVar.d;
            try {
                fctl.b(objW);
            } catch (Throwable th2) {
                th = th2;
                pgpVar.a();
                throw th;
            }
        }
        Set set = (Set) objW;
        if (!set.isEmpty()) {
            peg pegVar = this.d;
            set.getClass();
            if (!set.isEmpty()) {
                fduf fdufVar = pegVar.a;
                do {
                    objC = fdufVar.c();
                    int[] iArr2 = (int[]) objC;
                    int length = iArr2.length;
                    iArr = new int[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr[i3] = set.contains(Integer.valueOf(i3)) ? iArr2[i3] + 1 : iArr2[i3];
                    }
                } while (!fdufVar.g(objC, iArr));
            }
            this.j.invoke(set);
        }
        pgpVar.a();
        return set;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        if (r15 != r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c2, code lost:
    
        if (r15 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ca, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00c2 -> B:27:0x00c5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(pei peiVar, int i, fcxy fcxyVar) throws Throwable {
        pgi pgiVar;
        pei peiVar2;
        pei peiVar3;
        int i2;
        String[] strArr;
        int i3;
        int i4;
        String str;
        if (fcxyVar instanceof pgi) {
            pgiVar = (pgi) fcxyVar;
            int i5 = pgiVar.g;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                pgiVar.g = i5 - Integer.MIN_VALUE;
            } else {
                pgiVar = new pgi(this, fcxyVar);
            }
        }
        Object obj = pgiVar.e;
        fcyl fcylVar = fcyl.a;
        int i6 = pgiVar.g;
        if (i6 == 0) {
            fctl.b(obj);
            String strE = a.e(i, "INSERT OR IGNORE INTO room_table_modification_log VALUES(", ", 0)");
            pgiVar.a = peiVar;
            pgiVar.b = i;
            pgiVar.g = 1;
            Object objA = pfv.a(peiVar, strE, pgiVar);
            peiVar2 = peiVar;
        } else if (i6 == 1) {
            i = pgiVar.b;
            Object obj2 = pgiVar.a;
            fctl.b(obj);
            peiVar2 = obj2;
        } else {
            if (i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = pgiVar.d;
            i4 = pgiVar.c;
            i3 = pgiVar.b;
            strArr = pgiVar.i;
            str = pgiVar.h;
            Object obj3 = pgiVar.a;
            fctl.b(obj);
            pei peiVar4 = obj3;
            i4++;
            peiVar3 = peiVar4;
            if (i4 < i2) {
                return fctx.a;
            }
            String str2 = strArr[i4];
            boolean z = this.b;
            String strA = pfy.a(str, str2);
            StringBuilder sb = new StringBuilder("CREATE ");
            sb.append(true != z ? "" : "TEMP");
            sb.append(" TRIGGER IF NOT EXISTS `");
            sb.append(strA);
            sb.append("` AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
            sb.append(i3);
            sb.append(" AND invalidated = 0; END");
            String string = sb.toString();
            pgiVar.a = peiVar3;
            pgiVar.h = str;
            pgiVar.i = strArr;
            pgiVar.b = i3;
            pgiVar.c = i4;
            pgiVar.d = i2;
            pgiVar.g = 2;
            Object objA2 = pfv.a(peiVar3, string, pgiVar);
            peiVar4 = peiVar3;
        }
        String str3 = this.l[i];
        peiVar3 = peiVar2;
        i2 = 3;
        strArr = g;
        i3 = i;
        i4 = 0;
        str = str3;
        if (i4 < i2) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0078 -> B:20:0x007a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(pei peiVar, int i, fcxy fcxyVar) throws Throwable {
        pgj pgjVar;
        int i2;
        pei peiVar2;
        int i3;
        String[] strArr;
        String str;
        if (fcxyVar instanceof pgj) {
            pgjVar = (pgj) fcxyVar;
            int i4 = pgjVar.f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                pgjVar.f = i4 - Integer.MIN_VALUE;
            } else {
                pgjVar = new pgj(this, fcxyVar);
            }
        }
        Object obj = pgjVar.d;
        fcyl fcylVar = fcyl.a;
        int i5 = pgjVar.f;
        if (i5 == 0) {
            fctl.b(obj);
            String str2 = this.l[i];
            i2 = 0;
            peiVar2 = peiVar;
            i3 = 3;
            strArr = g;
            str = str2;
            if (i2 < i3) {
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = pgjVar.c;
            int i6 = pgjVar.b;
            strArr = pgjVar.h;
            String str3 = pgjVar.g;
            Object obj2 = pgjVar.a;
            fctl.b(obj);
            str = str3;
            pei peiVar3 = obj2;
            i2 = i6 + 1;
            peiVar2 = peiVar3;
            if (i2 < i3) {
                String str4 = "DROP TRIGGER IF EXISTS `" + pfy.a(str, strArr[i2]) + '`';
                pgjVar.a = peiVar2;
                pgjVar.g = str;
                pgjVar.h = strArr;
                pgjVar.b = i2;
                pgjVar.c = i3;
                pgjVar.f = 1;
                if (pfv.a(peiVar2, str4, pgjVar) == fcylVar) {
                    return fcylVar;
                }
                peiVar3 = peiVar2;
                i6 = i2;
                i2 = i6 + 1;
                peiVar2 = peiVar3;
                if (i2 < i3) {
                    return fctx.a;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) {
        pgk pgkVar;
        pgp pgpVar;
        if (fcxyVar instanceof pgk) {
            pgkVar = (pgk) fcxyVar;
            int i = pgkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                pgkVar.c = i - Integer.MIN_VALUE;
            } else {
                pgkVar = new pgk(this, fcxyVar);
            }
        }
        Object obj = pgkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = pgkVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            pex pexVar = this.a;
            pgp pgpVar2 = pexVar.h;
            if (pgpVar2.b()) {
                try {
                    pgm pgmVar = new pgm(this, null);
                    pgkVar.d = pgpVar2;
                    pgkVar.c = 1;
                    if (pexVar.w(pgmVar, pgkVar) == fcylVar) {
                        return fcylVar;
                    }
                    pgpVar = pgpVar2;
                    pgpVar.a();
                } catch (Throwable th) {
                    th = th;
                    pgpVar = pgpVar2;
                    pgpVar.a();
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pgpVar = pgkVar.d;
            try {
                fctl.b(obj);
                pgpVar.a();
            } catch (Throwable th2) {
                th = th2;
                pgpVar.a();
                throw th;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fcti f(String[] strArr) {
        fcxk fcxkVar = new fcxk();
        for (String str : strArr) {
            Map map = this.i;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Set set = (Set) map.get(lowerCase);
            if (set != null) {
                fcxkVar.addAll(set);
            } else {
                fcxkVar.add(str);
            }
        }
        String[] strArr2 = (String[]) fcwm.a(fcxkVar).toArray(new String[0]);
        int length = strArr2.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            String str2 = strArr2[i];
            Map map2 = this.k;
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            Integer num = (Integer) map2.get(lowerCase2);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(String.valueOf(str2)));
            }
            iArr[i] = num.intValue();
        }
        return new fcti(strArr2, iArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(fdae fdaeVar, fdae fdaeVar2) {
        fdaeVar.getClass();
        fdaeVar2.getClass();
        if (this.m.compareAndSet(false, true)) {
            fdil.d(this.a.k(), new fdjw("Room Invalidation Tracker Refresh"), null, new pgh(this, fdaeVar2, null), 2);
        }
    }
}
