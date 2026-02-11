package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.time.Duration;
import j$.time.Instant;
import java.util.List;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tbe extends dbwh {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/backup/CustomD2DSourceServiceImpl");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final szd e;
    public final aysi f;
    public final dhhc g;
    public final fcsu h;
    public final fcsu i;
    public final ariz j;
    public final arjg k;
    public final ahzu l;
    private final Context m;
    private final fcsu n;
    private final fcsu o;
    private final fdjx p;
    private final fcyh q;
    private final fcyh r;
    private final cogw s;
    private final fcsu t;
    private final fcsu u;
    private final fcsu v;
    private final fcsu w;
    private final fcsu x;
    private final fcsu y;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tbe(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, szd szdVar, fdjx fdjxVar, fcyh fcyhVar, fcyh fcyhVar2, aysi aysiVar, dhhc dhhcVar, cogw cogwVar, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, ariz arizVar, arjg arjgVar, ahzv ahzvVar, fcsu fcsuVar13) {
        context.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        aysiVar.getClass();
        dhhcVar.getClass();
        cogwVar.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        arjgVar.getClass();
        fcsuVar13.getClass();
        this.m = context;
        this.n = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.o = fcsuVar4;
        this.d = fcsuVar5;
        this.e = szdVar;
        this.p = fdjxVar;
        this.q = fcyhVar;
        this.r = fcyhVar2;
        this.f = aysiVar;
        this.g = dhhcVar;
        this.s = cogwVar;
        this.h = fcsuVar6;
        this.t = fcsuVar7;
        this.u = fcsuVar8;
        this.v = fcsuVar9;
        this.w = fcsuVar10;
        this.i = fcsuVar11;
        this.x = fcsuVar12;
        this.j = arizVar;
        this.k = arjgVar;
        this.y = fcsuVar13;
        this.l = ahzvVar.a(a, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void g(fcsf fcsfVar, tab tabVar) {
        Exception exc = tabVar.b;
        if (exc != null) {
            fcsfVar.b(exc);
        } else {
            fcsfVar.c(tabVar.a);
            fcsfVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x021a A[Catch: Exception -> 0x0232, TryCatch #4 {Exception -> 0x0232, blocks: (B:95:0x01dc, B:100:0x021a, B:102:0x0223, B:106:0x022b, B:88:0x01c7), top: B:128:0x01c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0101 A[Catch: Exception -> 0x007c, TryCatch #1 {Exception -> 0x007c, blocks: (B:22:0x0070, B:48:0x00f1, B:55:0x0101, B:58:0x012f, B:60:0x0133, B:61:0x0135, B:63:0x013c, B:65:0x0143, B:67:0x0148, B:69:0x014c, B:71:0x0150, B:73:0x0157, B:74:0x0159, B:64:0x0141), top: B:123:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012f A[Catch: Exception -> 0x007c, TryCatch #1 {Exception -> 0x007c, blocks: (B:22:0x0070, B:48:0x00f1, B:55:0x0101, B:58:0x012f, B:60:0x0133, B:61:0x0135, B:63:0x013c, B:65:0x0143, B:67:0x0148, B:69:0x014c, B:71:0x0150, B:73:0x0157, B:74:0x0159, B:64:0x0141), top: B:123:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0217  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dbwo dbwoVar, fbog fbogVar, fcxy fcxyVar) throws Throwable {
        tap tapVar;
        UUID uuid;
        Object obj;
        fdce fdceVar;
        boolean z;
        String str;
        fbog fbogVar2;
        boolean z2;
        int i;
        dbwo dbwoVar2 = dbwoVar;
        if (fcxyVar instanceof tap) {
            tapVar = (tap) fcxyVar;
            int i2 = tapVar.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tapVar.h = i2 - Integer.MIN_VALUE;
            } else {
                tapVar = new tap(this, fcxyVar);
            }
        }
        tap tapVar2 = tapVar;
        Object obj2 = tapVar2.f;
        fcyl fcylVar = fcyl.a;
        int i3 = tapVar2.h;
        if (i3 != 0) {
            if (i3 == 1) {
                boolean z3 = tapVar2.d;
                fdceVar = tapVar2.i;
                obj = tapVar2.c;
                fbog fbogVar3 = (fbog) tapVar2.b;
                dbwo dbwoVar3 = (dbwo) tapVar2.a;
                try {
                    fctl.b(obj2);
                    z = z3;
                    dbwoVar2 = dbwoVar3;
                    str = "com/google/android/apps/messaging/backup/CustomD2DSourceServiceImpl";
                    fbogVar2 = fbogVar3;
                    int i4 = (!z || ((Boolean) obj2).booleanValue()) ? 1 : 0;
                    if (!z) {
                        this.l.g("Getting backup database for transfer");
                        fcyh fcyhVarA = eicg.a(this.q);
                        tan tanVar = new tan(null, fdceVar, this, (evqs) obj, fbogVar2);
                        tapVar2.a = obj;
                        tapVar2.b = fdceVar;
                        tapVar2.c = null;
                        tapVar2.i = null;
                        tapVar2.e = i4;
                        tapVar2.h = 2;
                        if (fdin.a(fcyhVarA, tanVar, tapVar2) != fcylVar) {
                            uuid = null;
                            z2 = true;
                            i = i4;
                        }
                        return fcylVar;
                    }
                    dbwf dbwfVar = dbwoVar2.b;
                    if (dbwfVar == null) {
                        dbwfVar = dbwf.a;
                    }
                    z2 = true;
                    if ((dbwfVar.c == 3 ? (dbxg) dbwfVar.d : dbxg.a).c == 2) {
                        dbwf dbwfVar2 = dbwoVar2.b;
                        String str2 = (dbwfVar2 == null ? dbwf.a : dbwfVar2).e;
                        str2.getClass();
                        if (dbwfVar2 == null) {
                            dbwfVar2 = dbwf.a;
                        }
                        try {
                            dbxg dbxgVar = dbwfVar2.c == 3 ? (dbxg) dbwfVar2.d : dbxg.a;
                            MessageIdType messageIdType = new MessageIdType((dbxgVar.c == 2 ? (dbxe) dbxgVar.d : dbxe.a).d);
                            ekrw ekrwVarH = a.h();
                            ekrwVarH.X(eksq.a, "BugleD2d");
                            ekrd ekrdVar = (ekrd) ekrwVarH;
                            ekrdVar.X(cqnc.v, str2);
                            ekrdVar.X(cqnc.b, messageIdType);
                            ((ekrd) ekrdVar.h(str, "getCustomD2DItemInternal", 590, "CustomD2DSourceServiceImpl.kt")).q("Getting attachment for transfer");
                            long j = Long.parseLong(str2);
                            dbwf dbwfVar3 = dbwoVar2.b;
                            if (dbwfVar3 == null) {
                                dbwfVar3 = dbwf.a;
                            }
                            szf szfVar = new szf(j, messageIdType, dbwfVar3.f, "*/*");
                            fcyh fcyhVarA2 = eicg.a(this.q);
                            tao taoVar = new tao(null, fdceVar, this, szfVar, fbogVar2);
                            tapVar2.a = obj;
                            tapVar2.b = fdceVar;
                            uuid = null;
                            try {
                                tapVar2.c = null;
                                tapVar2.i = null;
                                tapVar2.e = i4;
                                tapVar2.h = 3;
                                if (fdin.a(fcyhVarA2, taoVar, tapVar2) == fcylVar) {
                                    return fcylVar;
                                }
                            } catch (Exception e) {
                                e = e;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            uuid = null;
                        }
                    } else {
                        uuid = null;
                    }
                    i = i4;
                    dbwp dbwpVar = (dbwp) dbwq.a.createBuilder();
                    boolean z4 = fdceVar.a;
                    dbwpVar.copyOnWrite();
                    dbwq dbwqVar = (dbwq) dbwpVar.instance;
                    dbwqVar.b |= 1;
                    dbwqVar.c = z4;
                    evsn evsnVarBuild = dbwpVar.build();
                    evsnVarBuild.getClass();
                    boolean z5 = fdceVar.a;
                    tab tabVar = new tab((dbwq) evsnVarBuild);
                    if (z2 != ((aqls) this.y.b()).a()) {
                    }
                    if (obj != null) {
                    }
                    return new tad(true, null, 1 == i, z5, tabVar, obj != null ? cobs.b((evqs) obj) : uuid, 2);
                } catch (Exception e3) {
                    e = e3;
                }
            } else {
                if (i3 != 2 && i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = tapVar2.e;
                fdceVar = (fdce) tapVar2.b;
                evqs evqsVar = (evqs) tapVar2.a;
                try {
                    fctl.b(obj2);
                    obj = evqsVar;
                    uuid = null;
                    z2 = true;
                    dbwp dbwpVar2 = (dbwp) dbwq.a.createBuilder();
                    boolean z42 = fdceVar.a;
                    dbwpVar2.copyOnWrite();
                    dbwq dbwqVar2 = (dbwq) dbwpVar2.instance;
                    dbwqVar2.b |= 1;
                    dbwqVar2.c = z42;
                    evsn evsnVarBuild2 = dbwpVar2.build();
                    evsnVarBuild2.getClass();
                    boolean z52 = fdceVar.a;
                    tab tabVar2 = new tab((dbwq) evsnVarBuild2);
                    Object obj3 = z2 != ((aqls) this.y.b()).a() ? uuid : obj;
                    return new tad(true, null, 1 == i, z52, tabVar2, obj3 != null ? cobs.b((evqs) obj3) : uuid, 2);
                } catch (Exception e4) {
                    e = e4;
                    obj = evqsVar;
                }
            }
            uuid = null;
            this.l.n(e, "Exception found while retrieving custom D2D item from the source.");
            enoq enoqVar = enoq.UNKNOWN;
            tab tabVar3 = new tab(dbwq.a, e);
            if (true != ((aqls) this.y.b()).a()) {
                obj = uuid;
            }
            return new tad(false, enoqVar, false, false, tabVar3, obj != null ? cobs.b((evqs) obj) : uuid, 12);
        }
        fctl.b(obj2);
        dbwf dbwfVar4 = dbwoVar2.b;
        if (dbwfVar4 == null) {
            dbwfVar4 = dbwf.a;
        }
        evqs evqsVar2 = (dbwfVar4.c == 3 ? (dbxg) dbwfVar4.d : dbxg.a).e;
        evqsVar2.getClass();
        try {
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleD2d");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/backup/CustomD2DSourceServiceImpl", "getCustomD2DItemInternal", 544, "CustomD2DSourceServiceImpl.kt")).t("Gathering items on source device for transfer [%s]", evqsVar2);
            fdceVar = new fdce();
            dbwf dbwfVar5 = dbwoVar2.b;
            if (dbwfVar5 == null) {
                dbwfVar5 = dbwf.a;
            }
            z = (dbwfVar5.c == 3 ? (dbxg) dbwfVar5.d : dbxg.a).c == 1;
            fcyh fcyhVarA3 = eicg.a(this.q);
            tam tamVar = new tam(null, this, dbwoVar2);
            tapVar2.a = dbwoVar2;
            tapVar2.b = fbogVar;
            tapVar2.c = evqsVar2;
            tapVar2.i = fdceVar;
            tapVar2.d = z;
            tapVar2.h = 1;
            Object objA = fdin.a(fcyhVarA3, tamVar, tapVar2);
            if (objA != fcylVar) {
                obj = evqsVar2;
                obj2 = objA;
                str = "com/google/android/apps/messaging/backup/CustomD2DSourceServiceImpl";
                fbogVar2 = fbogVar;
                if (z) {
                }
                if (!z) {
                }
                dbwp dbwpVar22 = (dbwp) dbwq.a.createBuilder();
                boolean z422 = fdceVar.a;
                dbwpVar22.copyOnWrite();
                dbwq dbwqVar22 = (dbwq) dbwpVar22.instance;
                dbwqVar22.b |= 1;
                dbwqVar22.c = z422;
                evsn evsnVarBuild22 = dbwpVar22.build();
                evsnVarBuild22.getClass();
                boolean z522 = fdceVar.a;
                tab tabVar22 = new tab((dbwq) evsnVarBuild22);
                if (z2 != ((aqls) this.y.b()).a()) {
                }
                if (obj3 != null) {
                }
                return new tad(true, null, 1 == i, z522, tabVar22, obj3 != null ? cobs.b((evqs) obj3) : uuid, 2);
            }
            return fcylVar;
        } catch (Exception e5) {
            e = e5;
            uuid = null;
            obj = evqsVar2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v12, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae A[Catch: Exception -> 0x036c, TryCatch #0 {Exception -> 0x036c, blocks: (B:13:0x0039, B:65:0x02a8, B:66:0x02b3, B:68:0x02b9, B:70:0x033f, B:16:0x0044, B:58:0x026a, B:60:0x0274, B:62:0x0279, B:19:0x0053, B:54:0x0159, B:22:0x005e, B:51:0x0135, B:25:0x0069, B:49:0x011b, B:28:0x0072, B:34:0x00a4, B:36:0x00ae, B:38:0x00b3, B:40:0x00be, B:42:0x00c8, B:44:0x00e6, B:46:0x00f8, B:55:0x024a, B:72:0x0353, B:73:0x035a, B:74:0x035b, B:75:0x0362, B:76:0x0363, B:77:0x036a, B:31:0x0079), top: B:82:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0135 A[Catch: Exception -> 0x036c, PHI: r0 r4 r9 r10
      0x0135: PHI (r0v25 java.lang.Object) = (r0v24 java.lang.Object), (r0v1 java.lang.Object) binds: [B:50:0x0133, B:22:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r4v12 fdce) = (r4v10 fdce), (r4v13 fdce) binds: [B:50:0x0133, B:22:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r9v10 java.util.UUID) = (r9v8 java.util.UUID), (r9v11 java.util.UUID) binds: [B:50:0x0133, B:22:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r10v4 dbwt) = (r10v2 dbwt), (r10v5 dbwt) binds: [B:50:0x0133, B:22:0x005e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x036c, blocks: (B:13:0x0039, B:65:0x02a8, B:66:0x02b3, B:68:0x02b9, B:70:0x033f, B:16:0x0044, B:58:0x026a, B:60:0x0274, B:62:0x0279, B:19:0x0053, B:54:0x0159, B:22:0x005e, B:51:0x0135, B:25:0x0069, B:49:0x011b, B:28:0x0072, B:34:0x00a4, B:36:0x00ae, B:38:0x00b3, B:40:0x00be, B:42:0x00c8, B:44:0x00e6, B:46:0x00f8, B:55:0x024a, B:72:0x0353, B:73:0x035a, B:74:0x035b, B:75:0x0362, B:76:0x0363, B:77:0x036a, B:31:0x0079), top: B:82:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0274 A[Catch: Exception -> 0x036c, TryCatch #0 {Exception -> 0x036c, blocks: (B:13:0x0039, B:65:0x02a8, B:66:0x02b3, B:68:0x02b9, B:70:0x033f, B:16:0x0044, B:58:0x026a, B:60:0x0274, B:62:0x0279, B:19:0x0053, B:54:0x0159, B:22:0x005e, B:51:0x0135, B:25:0x0069, B:49:0x011b, B:28:0x0072, B:34:0x00a4, B:36:0x00ae, B:38:0x00b3, B:40:0x00be, B:42:0x00c8, B:44:0x00e6, B:46:0x00f8, B:55:0x024a, B:72:0x0353, B:73:0x035a, B:74:0x035b, B:75:0x0362, B:76:0x0363, B:77:0x036a, B:31:0x0079), top: B:82:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02b9 A[Catch: Exception -> 0x036c, LOOP:0: B:66:0x02b3->B:68:0x02b9, LOOP_END, TryCatch #0 {Exception -> 0x036c, blocks: (B:13:0x0039, B:65:0x02a8, B:66:0x02b3, B:68:0x02b9, B:70:0x033f, B:16:0x0044, B:58:0x026a, B:60:0x0274, B:62:0x0279, B:19:0x0053, B:54:0x0159, B:22:0x005e, B:51:0x0135, B:25:0x0069, B:49:0x011b, B:28:0x0072, B:34:0x00a4, B:36:0x00ae, B:38:0x00b3, B:40:0x00be, B:42:0x00c8, B:44:0x00e6, B:46:0x00f8, B:55:0x024a, B:72:0x0353, B:73:0x035a, B:74:0x035b, B:75:0x0362, B:76:0x0363, B:77:0x036a, B:31:0x0079), top: B:82:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0363 A[Catch: Exception -> 0x036c, TryCatch #0 {Exception -> 0x036c, blocks: (B:13:0x0039, B:65:0x02a8, B:66:0x02b3, B:68:0x02b9, B:70:0x033f, B:16:0x0044, B:58:0x026a, B:60:0x0274, B:62:0x0279, B:19:0x0053, B:54:0x0159, B:22:0x005e, B:51:0x0135, B:25:0x0069, B:49:0x011b, B:28:0x0072, B:34:0x00a4, B:36:0x00ae, B:38:0x00b3, B:40:0x00be, B:42:0x00c8, B:44:0x00e6, B:46:0x00f8, B:55:0x024a, B:72:0x0353, B:73:0x035a, B:74:0x035b, B:75:0x0362, B:76:0x0363, B:77:0x036a, B:31:0x0079), top: B:82:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dbws dbwsVar, fcxy fcxyVar) throws Throwable {
        tay tayVar;
        long j;
        dbwt dbwtVar;
        tci tciVar;
        fdce fdceVar;
        UUID uuid;
        dbwt dbwtVar2;
        fdce fdceVar2;
        UUID uuid2;
        fdce fdceVar3;
        dbwt dbwtVar3;
        long j2;
        UUID uuid3;
        fcyh fcyhVarA;
        tax taxVar;
        List<szf> list;
        fdce fdceVar4;
        if (fcxyVar instanceof tay) {
            tayVar = (tay) fcxyVar;
            int i = tayVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                tayVar.e = i - Integer.MIN_VALUE;
            } else {
                tayVar = new tay(this, fcxyVar);
            }
        }
        Object objA = tayVar.c;
        fcyl fcylVar = fcyl.a;
        try {
            switch (tayVar.e) {
                case 0:
                    fctl.b(objA);
                    dbwt dbwtVar4 = (dbwt) dbwu.a.createBuilder();
                    dbwtVar4.getClass();
                    j = dbwsVar.b;
                    fcyh fcyhVarA2 = eicg.a(this.q);
                    tas tasVar = new tas(null, this);
                    tayVar.f = dbwtVar4;
                    tayVar.b = j;
                    tayVar.e = 1;
                    Object objA2 = fdin.a(fcyhVarA2, tasVar, tayVar);
                    if (objA2 != fcylVar) {
                        dbwtVar = dbwtVar4;
                        objA = objA2;
                        tciVar = (tci) objA;
                        if (!fdbq.f(tciVar, tci.a)) {
                            throw new IllegalStateException("No sessionData found in SharedPrefs");
                        }
                        if ((tciVar.b & 1) == 0) {
                            throw new IllegalStateException("No sessionId found in SharedPrefs");
                        }
                        String str = tciVar.c;
                        str.getClass();
                        if (str.length() <= 0) {
                            throw new IllegalStateException("Empty sessionId found in SharedPrefs");
                        }
                        UUID uuidFromString = UUID.fromString(tciVar.c);
                        if (!tciVar.d) {
                            this.l.k("Returning empty metadata list because transferFiles is false");
                            return new taf(true, uuidFromString, null, true, new tab(dbwtVar.build()), 4);
                        }
                        ahzu ahzuVar = this.l;
                        ahzuVar.h("Gathering metadata on source device: [%s]", uuidFromString);
                        fdceVar = new fdce();
                        if (j == Long.MIN_VALUE) {
                            fdceVar.a = true;
                            ahzuVar.g("Gathering database metadata");
                            fcyh fcyhVarA3 = eicg.a(this.q);
                            tat tatVar = new tat(null, dbwtVar, this);
                            tayVar.f = dbwtVar;
                            tayVar.g = uuidFromString;
                            tayVar.h = fdceVar;
                            tayVar.e = 2;
                            if (fdin.a(fcyhVarA3, tatVar, tayVar) != fcylVar) {
                                dbwtVar2 = dbwtVar;
                                fdceVar2 = fdceVar;
                                uuid2 = uuidFromString;
                                fcyh fcyhVarA4 = eicg.a(this.r);
                                tau tauVar = new tau(null, this, uuid2);
                                tayVar.f = dbwtVar2;
                                tayVar.g = uuid2;
                                tayVar.h = fdceVar2;
                                tayVar.e = 3;
                                objA = fdin.a(fcyhVarA4, tauVar, tayVar);
                                if (objA != fcylVar) {
                                    long jLongValue = ((Number) objA).longValue();
                                    fcyh fcyhVarA5 = eicg.a(this.q);
                                    tav tavVar = new tav(null);
                                    tayVar.f = dbwtVar2;
                                    tayVar.g = uuid2;
                                    tayVar.h = fdceVar2;
                                    tayVar.b = jLongValue;
                                    tayVar.e = 4;
                                    objA = fdin.a(fcyhVarA5, tavVar, tayVar);
                                    if (objA != fcylVar) {
                                        fdceVar3 = fdceVar2;
                                        dbwtVar3 = dbwtVar2;
                                        j2 = jLongValue;
                                        azpm azpmVar = (azpm) objA;
                                        dbxi dbxiVar = (dbxi) dbxj.a.createBuilder();
                                        dbxiVar.getClass();
                                        Object objB = this.t.b();
                                        objB.getClass();
                                        long jLongValue2 = ((Number) objB).longValue();
                                        dbxiVar.copyOnWrite();
                                        dbxj dbxjVar = (dbxj) dbxiVar.instance;
                                        dbxjVar.b |= 1;
                                        dbxjVar.c = jLongValue2;
                                        String strValueOf = String.valueOf(azpmVar.e());
                                        strValueOf.getClass();
                                        dbxiVar.copyOnWrite();
                                        dbxj dbxjVar2 = (dbxj) dbxiVar.instance;
                                        dbxjVar2.b = 2 | dbxjVar2.b;
                                        dbxjVar2.d = strValueOf;
                                        Instant instantD = azpmVar.d();
                                        instantD.getClass();
                                        evvp evvpVarB = evxd.b(instantD);
                                        dbxiVar.copyOnWrite();
                                        dbxj dbxjVar3 = (dbxj) dbxiVar.instance;
                                        dbxjVar3.e = evvpVarB;
                                        dbxjVar3.b |= 4;
                                        dbxl dbxlVar = dbxl.D2D_GOOGLE_MESSAGES;
                                        dbxlVar.getClass();
                                        dbxiVar.copyOnWrite();
                                        dbxj dbxjVar4 = (dbxj) dbxiVar.instance;
                                        dbxjVar4.f = dbxlVar.a();
                                        dbxjVar4.b |= 8;
                                        Object objB2 = this.o.b();
                                        objB2.getClass();
                                        long jLongValue3 = ((Number) objB2).longValue();
                                        dbxiVar.copyOnWrite();
                                        dbxj dbxjVar5 = (dbxj) dbxiVar.instance;
                                        dbxjVar5.b |= 16;
                                        dbxjVar5.g = jLongValue3;
                                        dbxiVar.copyOnWrite();
                                        dbxj dbxjVar6 = (dbxj) dbxiVar.instance;
                                        dbxjVar6.b |= 32;
                                        dbxjVar6.h = 150L;
                                        evsn evsnVarBuild = dbxiVar.build();
                                        evsnVarBuild.getClass();
                                        dbxf dbxfVar = (dbxf) dbxg.a.createBuilder();
                                        dbxfVar.getClass();
                                        dbxfVar.copyOnWrite();
                                        dbxg dbxgVar = (dbxg) dbxfVar.instance;
                                        dbxgVar.d = (dbxj) evsnVarBuild;
                                        dbxgVar.c = 1;
                                        uuid2.getClass();
                                        dbxh.b(cobs.a(uuid2), dbxfVar);
                                        dbxg dbxgVarA = dbxh.a(dbxfVar);
                                        dbwe dbweVar = (dbwe) dbwf.a.createBuilder();
                                        dbweVar.getClass();
                                        dbwg.c(dbxgVarA, dbweVar);
                                        dbwg.b("0", dbweVar);
                                        dbwg.d((int) j2, dbweVar);
                                        dbwtVar3.a(dbwg.a(dbweVar));
                                        uuid3 = uuid2;
                                        return new taf(true, uuid3, null, fdceVar3.a, new tab(dbwtVar3.build()), 4);
                                    }
                                }
                            }
                        } else {
                            ahzuVar.g("Gathering attachment metadata");
                            fcyh fcyhVarA6 = eicg.a(this.q);
                            taw tawVar = new taw(null, this, j);
                            tayVar.f = dbwtVar;
                            tayVar.g = uuidFromString;
                            tayVar.h = fdceVar;
                            tayVar.e = 5;
                            objA = fdin.a(fcyhVarA6, tawVar, tayVar);
                            if (objA != fcylVar) {
                                uuid = uuidFromString;
                                List list2 = (List) objA;
                                szf szfVar = (szf) fcva.T(list2);
                                long j3 = szfVar == null ? szfVar.a : 0L;
                                dbwtVar.copyOnWrite();
                                dbwu dbwuVar = (dbwu) dbwtVar.instance;
                                dbwu dbwuVar2 = dbwu.a;
                                dbwuVar.b |= 1;
                                dbwuVar.c = j3;
                                fcyhVarA = eicg.a(this.q);
                                taxVar = new tax(null, this, list2, fdceVar);
                                tayVar.f = dbwtVar;
                                tayVar.g = uuid;
                                tayVar.h = fdceVar;
                                tayVar.a = list2;
                                tayVar.e = 6;
                                if (fdin.a(fcyhVarA, taxVar, tayVar) != fcylVar) {
                                    list = list2;
                                    dbwtVar3 = dbwtVar;
                                    fdceVar4 = fdceVar;
                                    this.l.g("Building attachment metadata list");
                                    for (szf szfVar2 : list) {
                                        dbxd dbxdVar = (dbxd) dbxe.a.createBuilder();
                                        dbxdVar.getClass();
                                        long j4 = szfVar2.b.a;
                                        dbxdVar.copyOnWrite();
                                        dbxe dbxeVar = (dbxe) dbxdVar.instance;
                                        dbxeVar.b |= 2;
                                        dbxeVar.d = j4;
                                        long j5 = szfVar2.a;
                                        dbxdVar.copyOnWrite();
                                        dbxe dbxeVar2 = (dbxe) dbxdVar.instance;
                                        dbxeVar2.b |= 1;
                                        dbxeVar2.c = j5;
                                        evsn evsnVarBuild2 = dbxdVar.build();
                                        evsnVarBuild2.getClass();
                                        dbxf dbxfVar2 = (dbxf) dbxg.a.createBuilder();
                                        dbxfVar2.getClass();
                                        dbxfVar2.copyOnWrite();
                                        dbxg dbxgVar2 = (dbxg) dbxfVar2.instance;
                                        dbxgVar2.d = (dbxe) evsnVarBuild2;
                                        dbxgVar2.c = 2;
                                        uuid.getClass();
                                        dbxh.b(cobs.a(uuid), dbxfVar2);
                                        dbxg dbxgVarA2 = dbxh.a(dbxfVar2);
                                        dbwe dbweVar2 = (dbwe) dbwf.a.createBuilder();
                                        dbweVar2.getClass();
                                        dbwg.c(dbxgVarA2, dbweVar2);
                                        dbwg.b(String.valueOf(j5), dbweVar2);
                                        dbwg.d((int) szfVar2.c, dbweVar2);
                                        dbwtVar3.a(dbwg.a(dbweVar2));
                                    }
                                    fdceVar3 = fdceVar4;
                                    uuid3 = uuid;
                                    return new taf(true, uuid3, null, fdceVar3.a, new tab(dbwtVar3.build()), 4);
                                }
                            }
                        }
                    }
                    return fcylVar;
                case 1:
                    j = tayVar.b;
                    dbwtVar = tayVar.f;
                    fctl.b(objA);
                    tciVar = (tci) objA;
                    if (!fdbq.f(tciVar, tci.a)) {
                    }
                    break;
                case 2:
                    fdceVar2 = tayVar.h;
                    uuid2 = tayVar.g;
                    dbwtVar2 = tayVar.f;
                    fctl.b(objA);
                    fcyh fcyhVarA42 = eicg.a(this.r);
                    tau tauVar2 = new tau(null, this, uuid2);
                    tayVar.f = dbwtVar2;
                    tayVar.g = uuid2;
                    tayVar.h = fdceVar2;
                    tayVar.e = 3;
                    objA = fdin.a(fcyhVarA42, tauVar2, tayVar);
                    if (objA != fcylVar) {
                    }
                    return fcylVar;
                case 3:
                    fdceVar2 = tayVar.h;
                    uuid2 = tayVar.g;
                    dbwtVar2 = tayVar.f;
                    fctl.b(objA);
                    long jLongValue4 = ((Number) objA).longValue();
                    fcyh fcyhVarA52 = eicg.a(this.q);
                    tav tavVar2 = new tav(null);
                    tayVar.f = dbwtVar2;
                    tayVar.g = uuid2;
                    tayVar.h = fdceVar2;
                    tayVar.b = jLongValue4;
                    tayVar.e = 4;
                    objA = fdin.a(fcyhVarA52, tavVar2, tayVar);
                    if (objA != fcylVar) {
                    }
                    return fcylVar;
                case 4:
                    j2 = tayVar.b;
                    fdceVar3 = tayVar.h;
                    uuid2 = tayVar.g;
                    dbwtVar3 = tayVar.f;
                    fctl.b(objA);
                    azpm azpmVar2 = (azpm) objA;
                    dbxi dbxiVar2 = (dbxi) dbxj.a.createBuilder();
                    dbxiVar2.getClass();
                    Object objB3 = this.t.b();
                    objB3.getClass();
                    long jLongValue22 = ((Number) objB3).longValue();
                    dbxiVar2.copyOnWrite();
                    dbxj dbxjVar7 = (dbxj) dbxiVar2.instance;
                    dbxjVar7.b |= 1;
                    dbxjVar7.c = jLongValue22;
                    String strValueOf2 = String.valueOf(azpmVar2.e());
                    strValueOf2.getClass();
                    dbxiVar2.copyOnWrite();
                    dbxj dbxjVar22 = (dbxj) dbxiVar2.instance;
                    dbxjVar22.b = 2 | dbxjVar22.b;
                    dbxjVar22.d = strValueOf2;
                    Instant instantD2 = azpmVar2.d();
                    instantD2.getClass();
                    evvp evvpVarB2 = evxd.b(instantD2);
                    dbxiVar2.copyOnWrite();
                    dbxj dbxjVar32 = (dbxj) dbxiVar2.instance;
                    dbxjVar32.e = evvpVarB2;
                    dbxjVar32.b |= 4;
                    dbxl dbxlVar2 = dbxl.D2D_GOOGLE_MESSAGES;
                    dbxlVar2.getClass();
                    dbxiVar2.copyOnWrite();
                    dbxj dbxjVar42 = (dbxj) dbxiVar2.instance;
                    dbxjVar42.f = dbxlVar2.a();
                    dbxjVar42.b |= 8;
                    Object objB22 = this.o.b();
                    objB22.getClass();
                    long jLongValue32 = ((Number) objB22).longValue();
                    dbxiVar2.copyOnWrite();
                    dbxj dbxjVar52 = (dbxj) dbxiVar2.instance;
                    dbxjVar52.b |= 16;
                    dbxjVar52.g = jLongValue32;
                    dbxiVar2.copyOnWrite();
                    dbxj dbxjVar62 = (dbxj) dbxiVar2.instance;
                    dbxjVar62.b |= 32;
                    dbxjVar62.h = 150L;
                    evsn evsnVarBuild3 = dbxiVar2.build();
                    evsnVarBuild3.getClass();
                    dbxf dbxfVar3 = (dbxf) dbxg.a.createBuilder();
                    dbxfVar3.getClass();
                    dbxfVar3.copyOnWrite();
                    dbxg dbxgVar3 = (dbxg) dbxfVar3.instance;
                    dbxgVar3.d = (dbxj) evsnVarBuild3;
                    dbxgVar3.c = 1;
                    uuid2.getClass();
                    dbxh.b(cobs.a(uuid2), dbxfVar3);
                    dbxg dbxgVarA3 = dbxh.a(dbxfVar3);
                    dbwe dbweVar3 = (dbwe) dbwf.a.createBuilder();
                    dbweVar3.getClass();
                    dbwg.c(dbxgVarA3, dbweVar3);
                    dbwg.b("0", dbweVar3);
                    dbwg.d((int) j2, dbweVar3);
                    dbwtVar3.a(dbwg.a(dbweVar3));
                    uuid3 = uuid2;
                    return new taf(true, uuid3, null, fdceVar3.a, new tab(dbwtVar3.build()), 4);
                case 5:
                    fdce fdceVar5 = tayVar.h;
                    uuid = tayVar.g;
                    dbwt dbwtVar5 = tayVar.f;
                    fctl.b(objA);
                    fdceVar = fdceVar5;
                    dbwtVar = dbwtVar5;
                    List list22 = (List) objA;
                    szf szfVar3 = (szf) fcva.T(list22);
                    if (szfVar3 == null) {
                    }
                    dbwtVar.copyOnWrite();
                    dbwu dbwuVar3 = (dbwu) dbwtVar.instance;
                    dbwu dbwuVar22 = dbwu.a;
                    dbwuVar3.b |= 1;
                    dbwuVar3.c = j3;
                    fcyhVarA = eicg.a(this.q);
                    taxVar = new tax(null, this, list22, fdceVar);
                    tayVar.f = dbwtVar;
                    tayVar.g = uuid;
                    tayVar.h = fdceVar;
                    tayVar.a = list22;
                    tayVar.e = 6;
                    if (fdin.a(fcyhVarA, taxVar, tayVar) != fcylVar) {
                    }
                    return fcylVar;
                case 6:
                    Object obj = tayVar.a;
                    fdceVar4 = tayVar.h;
                    uuid = tayVar.g;
                    dbwtVar3 = tayVar.f;
                    fctl.b(objA);
                    list = obj;
                    this.l.g("Building attachment metadata list");
                    while (r0.hasNext()) {
                    }
                    fdceVar3 = fdceVar4;
                    uuid3 = uuid;
                    return new taf(true, uuid3, null, fdceVar3.a, new tab(dbwtVar3.build()), 4);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e) {
            this.l.n(e, "Exception found while retrieving metadata.");
            return new taf(false, null, enoq.UNEXPECTED_EXCEPTION, false, new tab(dbwu.a, e), 8);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x019c, code lost:
    
        if (r3 != r7) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0139 A[Catch: Exception -> 0x0226, TryCatch #2 {Exception -> 0x0226, blocks: (B:65:0x01da, B:67:0x01ea, B:71:0x01fd, B:20:0x004e, B:59:0x019e, B:60:0x01a6, B:23:0x005b, B:25:0x007b, B:27:0x009f, B:29:0x00ad, B:31:0x00d3, B:33:0x00d7, B:35:0x00de, B:37:0x00f9, B:43:0x0113, B:45:0x0139, B:47:0x015b, B:49:0x015f, B:51:0x0166, B:53:0x016a, B:54:0x016c, B:57:0x0184, B:50:0x0164, B:39:0x00fe, B:41:0x010e, B:34:0x00dc), top: B:81:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015b A[Catch: Exception -> 0x0226, TryCatch #2 {Exception -> 0x0226, blocks: (B:65:0x01da, B:67:0x01ea, B:71:0x01fd, B:20:0x004e, B:59:0x019e, B:60:0x01a6, B:23:0x005b, B:25:0x007b, B:27:0x009f, B:29:0x00ad, B:31:0x00d3, B:33:0x00d7, B:35:0x00de, B:37:0x00f9, B:43:0x0113, B:45:0x0139, B:47:0x015b, B:49:0x015f, B:51:0x0166, B:53:0x016a, B:54:0x016c, B:57:0x0184, B:50:0x0164, B:39:0x00fe, B:41:0x010e, B:34:0x00dc), top: B:81:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01da A[Catch: Exception -> 0x0226, TRY_ENTER, TryCatch #2 {Exception -> 0x0226, blocks: (B:65:0x01da, B:67:0x01ea, B:71:0x01fd, B:20:0x004e, B:59:0x019e, B:60:0x01a6, B:23:0x005b, B:25:0x007b, B:27:0x009f, B:29:0x00ad, B:31:0x00d3, B:33:0x00d7, B:35:0x00de, B:37:0x00f9, B:43:0x0113, B:45:0x0139, B:47:0x015b, B:49:0x015f, B:51:0x0166, B:53:0x016a, B:54:0x016c, B:57:0x0184, B:50:0x0164, B:39:0x00fe, B:41:0x010e, B:34:0x00dc), top: B:81:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ea A[Catch: Exception -> 0x0226, TryCatch #2 {Exception -> 0x0226, blocks: (B:65:0x01da, B:67:0x01ea, B:71:0x01fd, B:20:0x004e, B:59:0x019e, B:60:0x01a6, B:23:0x005b, B:25:0x007b, B:27:0x009f, B:29:0x00ad, B:31:0x00d3, B:33:0x00d7, B:35:0x00de, B:37:0x00f9, B:43:0x0113, B:45:0x0139, B:47:0x015b, B:49:0x015f, B:51:0x0166, B:53:0x016a, B:54:0x016c, B:57:0x0184, B:50:0x0164, B:39:0x00fe, B:41:0x010e, B:34:0x00dc), top: B:81:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r4v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dbww dbwwVar, UUID uuid, fcxy fcxyVar) throws Throwable {
        tbd tbdVar;
        dbwx dbwxVar;
        enoq enoqVar;
        enoq enoqVar2;
        enoq enoqVar3;
        dbwx dbwxVar2;
        ?? BooleanValue;
        dbwx dbwxVar3;
        fcyh fcyhVarA;
        tbc tbcVar;
        int i;
        dbww dbwwVar2 = dbwwVar;
        UUID uuid2 = uuid;
        if (fcxyVar instanceof tbd) {
            tbdVar = (tbd) fcxyVar;
            int i2 = tbdVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tbdVar.e = i2 - Integer.MIN_VALUE;
            } else {
                tbdVar = new tbd(this, fcxyVar);
            }
        }
        tbd tbdVar2 = tbdVar;
        Object objA = tbdVar2.c;
        fcyl fcylVar = fcyl.a;
        int i3 = tbdVar2.e;
        try {
            try {
                if (i3 == 0) {
                    fctl.b(objA);
                    ahzu ahzuVar = this.l;
                    ahzuVar.h("Starting handshake on source device: [%s]", uuid2);
                    dbwxVar = (dbwx) dbwy.a.createBuilder();
                    dbwxVar.getClass();
                    if (!((apvd) this.n.b()).a()) {
                        ahzuVar.g("Improved D2D backup and restore not enabled, flag not enabled");
                        dbwxVar.copyOnWrite();
                        dbwy dbwyVar = (dbwy) dbwxVar.instance;
                        dbwyVar.b |= 1;
                        dbwyVar.c = false;
                        return new tag(false, enoq.NOT_ENABLED, new tab(dbwxVar.build()));
                    }
                    if (!((crnp) this.x.b()).d()) {
                        this.l.g("Improved D2D backup and restore not enabled, not default SMS app");
                        dbwxVar.copyOnWrite();
                        dbwy dbwyVar2 = (dbwy) dbwxVar.instance;
                        dbwyVar2.b |= 1;
                        dbwyVar2.c = false;
                        return new tag(false, enoq.NOT_DEFAULT_SMS_APP, new tab(dbwxVar.build()));
                    }
                    long j = (dbwwVar2.b == 1 ? (dbxn) dbwwVar2.c : dbxn.a).c;
                    long j2 = cswl.a(this.m).b;
                    fcsu fcsuVar = this.u;
                    if (j2 < ((Number) fcsuVar.b()).longValue()) {
                        enoqVar2 = enoq.SOURCE_MESSAGES_VERSION_TOO_LOW;
                    } else if (j < ((Number) this.v.b()).longValue()) {
                        enoqVar2 = enoq.TARGET_MESSAGES_VERSION_TOO_LOW;
                    } else {
                        enoqVar = null;
                        Object objB = this.v.b();
                        objB.getClass();
                        long jLongValue = ((Number) objB).longValue();
                        Object objB2 = fcsuVar.b();
                        objB2.getClass();
                        tai taiVar = new tai(j, j2, jLongValue, ((Number) objB2).longValue(), enoqVar);
                        enoqVar3 = taiVar.a;
                        if (enoqVar3 == null) {
                            ahzuVar.l("Incompatible Messages version found: %s", taiVar);
                            dbwxVar.copyOnWrite();
                            dbwy dbwyVar3 = (dbwy) dbwxVar.instance;
                            dbwyVar3.b |= 1;
                            dbwyVar3.c = false;
                            return new tag(false, enoqVar3, new tab(dbwxVar.build()));
                        }
                        dbxp dbxpVar = (dbwwVar2.b == 1 ? (dbxn) dbwwVar2.c : dbxn.a).e;
                        if (dbxpVar == null) {
                            dbxpVar = dbxp.a;
                        }
                        dbxpVar.getClass();
                        if (dbxpVar.f >= ((Number) this.w.b()).longValue()) {
                            dbwxVar2 = dbwxVar;
                            BooleanValue = 1;
                            dbww dbwwVar3 = dbwwVar2;
                            UUID uuid3 = uuid2;
                            dbwxVar2.copyOnWrite();
                            dbwy dbwyVar4 = (dbwy) dbwxVar2.instance;
                            dbwy dbwyVar5 = dbwy.a;
                            dbwyVar4.b |= 1;
                            dbwyVar4.c = true;
                            fcyhVarA = eicg.a(this.q);
                            tbcVar = new tbc(null, this, uuid3, BooleanValue, dbwwVar3);
                            tbdVar2.a = dbwxVar2;
                            tbdVar2.f = null;
                            tbdVar2.g = null;
                            tbdVar2.b = BooleanValue;
                            tbdVar2.e = 2;
                            if (fdin.a(fcyhVarA, tbcVar, tbdVar2) != fcylVar) {
                                i = BooleanValue;
                                dbwxVar3 = dbwxVar2;
                                if (i == 0) {
                                }
                            }
                            return fcylVar;
                        }
                        tbdVar2.a = dbwwVar2;
                        tbdVar2.f = uuid2;
                        tbdVar2.g = dbwxVar;
                        tbdVar2.e = 1;
                        objA = fdin.a(eicg.a(this.q), new taj(null, dbxpVar, this), tbdVar2);
                    }
                    enoqVar = enoqVar2;
                    Object objB3 = this.v.b();
                    objB3.getClass();
                    long jLongValue2 = ((Number) objB3).longValue();
                    Object objB22 = fcsuVar.b();
                    objB22.getClass();
                    tai taiVar2 = new tai(j, j2, jLongValue2, ((Number) objB22).longValue(), enoqVar);
                    enoqVar3 = taiVar2.a;
                    if (enoqVar3 == null) {
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i = tbdVar2.b;
                        dbwxVar3 = (dbwx) tbdVar2.a;
                        try {
                            fctl.b(objA);
                            return i == 0 ? new tag(true, null, new tab(dbwxVar3.build())) : new tag(false, enoq.HEURISTICS_FAILED_TRANSFER_ZERO_FILES, new tab(dbwxVar3.build()));
                        } catch (Exception e) {
                            e = e;
                            this.l.n(e, "Failed to create backup database");
                            dbwxVar3.copyOnWrite();
                            dbwy dbwyVar6 = (dbwy) dbwxVar3.instance;
                            dbwy dbwyVar7 = dbwy.a;
                            dbwyVar6.b |= 1;
                            dbwyVar6.c = false;
                            return new tag(false, enoq.FAILED_TO_CREATE_BACKUP, new tab(dbwxVar3.build()));
                        }
                    }
                    dbwx dbwxVar4 = tbdVar2.g;
                    uuid2 = tbdVar2.f;
                    dbww dbwwVar4 = (dbww) tbdVar2.a;
                    fctl.b(objA);
                    dbwxVar = dbwxVar4;
                    dbwwVar2 = dbwwVar4;
                }
                fcyhVarA = eicg.a(this.q);
                tbcVar = new tbc(null, this, uuid3, BooleanValue, dbwwVar3);
                tbdVar2.a = dbwxVar2;
                tbdVar2.f = null;
                tbdVar2.g = null;
                tbdVar2.b = BooleanValue;
                tbdVar2.e = 2;
                if (fdin.a(fcyhVarA, tbcVar, tbdVar2) != fcylVar) {
                }
                return fcylVar;
            } catch (Exception e2) {
                e = e2;
                dbwxVar3 = dbwxVar2;
                this.l.n(e, "Failed to create backup database");
                dbwxVar3.copyOnWrite();
                dbwy dbwyVar62 = (dbwy) dbwxVar3.instance;
                dbwy dbwyVar72 = dbwy.a;
                dbwyVar62.b |= 1;
                dbwyVar62.c = false;
                return new tag(false, enoq.FAILED_TO_CREATE_BACKUP, new tab(dbwxVar3.build()));
            }
            dbwxVar2 = dbwxVar;
            BooleanValue = ((Boolean) objA).booleanValue();
            dbww dbwwVar32 = dbwwVar2;
            UUID uuid32 = uuid2;
            dbwxVar2.copyOnWrite();
            dbwy dbwyVar42 = (dbwy) dbwxVar2.instance;
            dbwy dbwyVar52 = dbwy.a;
            dbwyVar42.b |= 1;
            dbwyVar42.c = true;
        } catch (Exception e3) {
            this.l.n(e3, "Exception found during source handshake.");
            return new tag(false, enoq.UNEXPECTED_EXCEPTION, new tab(dbwy.a, e3));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dbwh
    public final void d(dbwo dbwoVar, fcsf fcsfVar) {
        auvw.k(this.p, null, null, new tal(this, dbwoVar, fbog.k(), fcsfVar, Duration.ofMillis(this.s.a()), null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dbwh
    public final void e(dbws dbwsVar, fcsf fcsfVar) {
        auvw.k(this.p, null, null, new tar(this, dbwsVar, fcsfVar, Duration.ofMillis(this.s.a()), null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dbwh
    public final void f(dbww dbwwVar, fcsf fcsfVar) {
        Duration durationOfMillis = Duration.ofMillis(this.s.a());
        evqs evqsVar = (dbwwVar.b == 1 ? (dbxn) dbwwVar.c : dbxn.a).f;
        evqsVar.getClass();
        fdjx fdjxVar = this.p;
        UUID uuidC = cobs.c(evqsVar);
        auvw.k(fdjxVar, null, null, new taz(this, uuidC, null), 3);
        auvw.k(fdjxVar, null, null, new tbb(this, dbwwVar, uuidC, fcsfVar, durationOfMillis, null), 3);
    }
}
