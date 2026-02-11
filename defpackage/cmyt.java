package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmyt implements eqei {
    public static final cczi a = cdag.b("tg_log_prewarm_success", false);
    public static final cczi b = cdag.b("tg_log_prewarm_failure", true);
    public static final cczi c = cdag.b("tg_log_sending", false);
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmyt(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e2 A[Catch: all -> 0x01d4, TryCatch #0 {all -> 0x01d4, blocks: (B:3:0x0006, B:5:0x0036, B:7:0x003d, B:15:0x0061, B:23:0x0081, B:25:0x0085, B:27:0x008c, B:34:0x00a7, B:35:0x00b2, B:37:0x00c0, B:39:0x00c5, B:42:0x00d2, B:50:0x00e2, B:52:0x0102, B:54:0x0109, B:53:0x0107, B:55:0x0114, B:57:0x0120, B:59:0x0125, B:62:0x0132, B:67:0x013c, B:69:0x014a, B:70:0x015d, B:77:0x01a2, B:79:0x01a8, B:81:0x01af, B:83:0x01c9, B:80:0x01ad, B:74:0x017a, B:76:0x018f, B:71:0x0165, B:73:0x0173, B:32:0x0099, B:26:0x008a, B:19:0x006a, B:22:0x0074, B:11:0x004a, B:14:0x0054, B:6:0x003b), top: B:92:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0165 A[Catch: all -> 0x01d4, TryCatch #0 {all -> 0x01d4, blocks: (B:3:0x0006, B:5:0x0036, B:7:0x003d, B:15:0x0061, B:23:0x0081, B:25:0x0085, B:27:0x008c, B:34:0x00a7, B:35:0x00b2, B:37:0x00c0, B:39:0x00c5, B:42:0x00d2, B:50:0x00e2, B:52:0x0102, B:54:0x0109, B:53:0x0107, B:55:0x0114, B:57:0x0120, B:59:0x0125, B:62:0x0132, B:67:0x013c, B:69:0x014a, B:70:0x015d, B:77:0x01a2, B:79:0x01a8, B:81:0x01af, B:83:0x01c9, B:80:0x01ad, B:74:0x017a, B:76:0x018f, B:71:0x0165, B:73:0x0173, B:32:0x0099, B:26:0x008a, B:19:0x006a, B:22:0x0074, B:11:0x004a, B:14:0x0054, B:6:0x003b), top: B:92:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018f A[Catch: all -> 0x01d4, TryCatch #0 {all -> 0x01d4, blocks: (B:3:0x0006, B:5:0x0036, B:7:0x003d, B:15:0x0061, B:23:0x0081, B:25:0x0085, B:27:0x008c, B:34:0x00a7, B:35:0x00b2, B:37:0x00c0, B:39:0x00c5, B:42:0x00d2, B:50:0x00e2, B:52:0x0102, B:54:0x0109, B:53:0x0107, B:55:0x0114, B:57:0x0120, B:59:0x0125, B:62:0x0132, B:67:0x013c, B:69:0x014a, B:70:0x015d, B:77:0x01a2, B:79:0x01a8, B:81:0x01af, B:83:0x01c9, B:80:0x01ad, B:74:0x017a, B:76:0x018f, B:71:0x0165, B:73:0x0173, B:32:0x0099, B:26:0x008a, B:19:0x006a, B:22:0x0074, B:11:0x004a, B:14:0x0054, B:6:0x003b), top: B:92:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a8 A[Catch: all -> 0x01d4, TryCatch #0 {all -> 0x01d4, blocks: (B:3:0x0006, B:5:0x0036, B:7:0x003d, B:15:0x0061, B:23:0x0081, B:25:0x0085, B:27:0x008c, B:34:0x00a7, B:35:0x00b2, B:37:0x00c0, B:39:0x00c5, B:42:0x00d2, B:50:0x00e2, B:52:0x0102, B:54:0x0109, B:53:0x0107, B:55:0x0114, B:57:0x0120, B:59:0x0125, B:62:0x0132, B:67:0x013c, B:69:0x014a, B:70:0x015d, B:77:0x01a2, B:79:0x01a8, B:81:0x01af, B:83:0x01c9, B:80:0x01ad, B:74:0x017a, B:76:0x018f, B:71:0x0165, B:73:0x0173, B:32:0x0099, B:26:0x008a, B:19:0x006a, B:22:0x0074, B:11:0x004a, B:14:0x0054, B:6:0x003b), top: B:92:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ad A[Catch: all -> 0x01d4, TryCatch #0 {all -> 0x01d4, blocks: (B:3:0x0006, B:5:0x0036, B:7:0x003d, B:15:0x0061, B:23:0x0081, B:25:0x0085, B:27:0x008c, B:34:0x00a7, B:35:0x00b2, B:37:0x00c0, B:39:0x00c5, B:42:0x00d2, B:50:0x00e2, B:52:0x0102, B:54:0x0109, B:53:0x0107, B:55:0x0114, B:57:0x0120, B:59:0x0125, B:62:0x0132, B:67:0x013c, B:69:0x014a, B:70:0x015d, B:77:0x01a2, B:79:0x01a8, B:81:0x01af, B:83:0x01c9, B:80:0x01ad, B:74:0x017a, B:76:0x018f, B:71:0x0165, B:73:0x0173, B:32:0x0099, B:26:0x008a, B:19:0x006a, B:22:0x0074, B:11:0x004a, B:14:0x0054, B:6:0x003b), top: B:92:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c9 A[Catch: all -> 0x01d4, TRY_LEAVE, TryCatch #0 {all -> 0x01d4, blocks: (B:3:0x0006, B:5:0x0036, B:7:0x003d, B:15:0x0061, B:23:0x0081, B:25:0x0085, B:27:0x008c, B:34:0x00a7, B:35:0x00b2, B:37:0x00c0, B:39:0x00c5, B:42:0x00d2, B:50:0x00e2, B:52:0x0102, B:54:0x0109, B:53:0x0107, B:55:0x0114, B:57:0x0120, B:59:0x0125, B:62:0x0132, B:67:0x013c, B:69:0x014a, B:70:0x015d, B:77:0x01a2, B:79:0x01a8, B:81:0x01af, B:83:0x01c9, B:80:0x01ad, B:74:0x017a, B:76:0x018f, B:71:0x0165, B:73:0x0173, B:32:0x0099, B:26:0x008a, B:19:0x006a, B:22:0x0074, B:11:0x004a, B:14:0x0054, B:6:0x003b), top: B:92:0x0006 }] */
    @Override // defpackage.eqei
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(exzo exzoVar) {
        int iB;
        boolean zBooleanValue;
        cmxn cmxnVar;
        int iA;
        int i;
        dzfh dzfhVar;
        int iA2;
        int i2;
        int iB2;
        eieu eieuVarK = eiiy.k("TachygramEventListener::onEvent");
        try {
            ellg ellgVar = (ellg) ellh.a.createBuilder();
            ellf ellfVar = ellf.TACHYGRAM_EVENT;
            ellgVar.copyOnWrite();
            ellh ellhVar = (ellh) ellgVar.instance;
            ellhVar.j = ellfVar.f11do;
            ellhVar.b |= 1;
            ellgVar.copyOnWrite();
            ellh ellhVar2 = (ellh) ellgVar.instance;
            ellhVar2.aU = exzoVar;
            ellhVar2.e |= VCardConfig.FLAG_APPEND_TYPE_PARAM;
            exzu exzuVar = exzoVar.c == 3 ? (exzu) exzoVar.d : exzu.a;
            int i3 = exzuVar.c;
            int iA3 = exzt.a(i3);
            int i4 = 4;
            if (iA3 != 0 && iA3 == 5 && (iB = exzi.b(exzuVar.e)) != 0 && iB == 4) {
                zBooleanValue = ((Boolean) b.e()).booleanValue();
            } else {
                int iA4 = exzt.a(i3);
                if (iA4 == 0 || iA4 != 5 || (iB2 = exzi.b(exzuVar.e)) == 0 || iB2 != 3) {
                    int iA5 = exzq.a((exzoVar.c == 1 ? (exzr) exzoVar.d : exzr.a).f);
                    if (iA5 != 0 && iA5 == 10) {
                        zBooleanValue = ((Boolean) c.e()).booleanValue();
                    }
                    ((aill) this.d.b()).j(ellgVar);
                    cnhu cnhuVar = (cnhu) this.e.b();
                    if (exzoVar.c == 1 && (exzoVar.b & 1) != 0) {
                        iA2 = exzq.a(((exzr) exzoVar.d).f);
                        if (iA2 == 0) {
                            iA2 = 1;
                        }
                        i2 = iA2 - 2;
                        if (i2 != 1 || i2 == 3) {
                            i4 = 9;
                        } else if (i2 != 8) {
                            i4 = 2;
                        }
                        if (i4 == 2) {
                            fhay fhayVar = (fhay) fhaz.a.createBuilder();
                            String str = exzoVar.f;
                            fhayVar.copyOnWrite();
                            fhaz fhazVar = (fhaz) fhayVar.instance;
                            str.getClass();
                            fhazVar.b = str;
                            cnhuVar.c((fhaz) fhayVar.build(), basd.a((exzoVar.c == 1 ? (exzr) exzoVar.d : exzr.a).c), i4, 43);
                        }
                    }
                    cmxnVar = (cmxn) this.f.b();
                    if (exzoVar.c == 1 && (exzoVar.b & 1) != 0) {
                        iA = exzq.a(((exzr) exzoVar.d).f);
                        if (iA == 0) {
                            iA = 1;
                        }
                        i = iA - 2;
                        if (i == 1) {
                            if (i != 3) {
                                if (i == 8) {
                                    if (((Boolean) cmxn.p.e()).booleanValue()) {
                                        ((ajfx) cmxnVar.s.b()).f(cmxn.e, cmxnVar.w.get());
                                    }
                                    dzfhVar = new dzfh("ToTachygramStartingSendMessageGrpc");
                                }
                            }
                            "application/vnd.gsma.rcs-ft-http+xml".equals((exzoVar.c == 1 ? (exzr) exzoVar.d : exzr.a).d);
                            cmxnVar.j(exzoVar.f, dzfhVar, cmxn.i);
                            if (((Boolean) cmxn.n.e()).booleanValue()) {
                                cmxnVar.j(exzoVar.f, dzfhVar, cmxn.k);
                            }
                        } else if (((Boolean) cmxn.o.e()).booleanValue()) {
                            cmxnVar.g(cmxm.TACHYGRAM_FINISHED_SENDING, exzoVar.f);
                        }
                        dzfhVar = new dzfh("ToTachygramFinishedSendMessageGrpc");
                        if (((Boolean) cmxn.p.e()).booleanValue()) {
                            ((ajfx) cmxnVar.s.b()).f(cmxn.f, cmxnVar.w.get());
                        }
                        "application/vnd.gsma.rcs-ft-http+xml".equals((exzoVar.c == 1 ? (exzr) exzoVar.d : exzr.a).d);
                        cmxnVar.j(exzoVar.f, dzfhVar, cmxn.i);
                        if (((Boolean) cmxn.n.e()).booleanValue()) {
                        }
                    }
                    eieuVarK.close();
                }
                zBooleanValue = ((Boolean) a.e()).booleanValue();
            }
            if (zBooleanValue) {
                ((aill) this.d.b()).j(ellgVar);
            }
            cnhu cnhuVar2 = (cnhu) this.e.b();
            if (exzoVar.c == 1) {
                iA2 = exzq.a(((exzr) exzoVar.d).f);
                if (iA2 == 0) {
                }
                i2 = iA2 - 2;
                if (i2 != 1) {
                    i4 = 9;
                    if (i4 == 2) {
                    }
                }
            }
            cmxnVar = (cmxn) this.f.b();
            if (exzoVar.c == 1) {
                iA = exzq.a(((exzr) exzoVar.d).f);
                if (iA == 0) {
                }
                i = iA - 2;
                if (i == 1) {
                }
                dzfhVar = new dzfh("ToTachygramFinishedSendMessageGrpc");
                if (((Boolean) cmxn.p.e()).booleanValue()) {
                }
                "application/vnd.gsma.rcs-ft-http+xml".equals((exzoVar.c == 1 ? (exzr) exzoVar.d : exzr.a).d);
                cmxnVar.j(exzoVar.f, dzfhVar, cmxn.i);
                if (((Boolean) cmxn.n.e()).booleanValue()) {
                }
            }
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
