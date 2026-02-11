package defpackage;

import j$.time.Duration;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tbn {
    private static final eksp d = eksp.c("BugleD2d");
    public final fcsu a;
    public final fdjx b;
    public final dhhc c;
    private final fcyh e;
    private final cogw f;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tbn(fcsu fcsuVar, fdjx fdjxVar, fcyh fcyhVar, dhhc dhhcVar, cogw cogwVar, fcsu fcsuVar2) {
        fcsuVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        dhhcVar.getClass();
        cogwVar.getClass();
        fcsuVar2.getClass();
        this.a = fcsuVar;
        this.b = fdjxVar;
        this.e = fcyhVar;
        this.c = dhhcVar;
        this.f = cogwVar;
        this.g = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Duration d(Duration duration) {
        Duration durationMinus = Duration.ofMillis(this.f.a()).minus(duration);
        durationMinus.getClass();
        return durationMinus;
    }

    /* JADX DEBUG: Class process forced to load method for inline: tcd.d(tcd, int, enoq, java.util.UUID, dbxl, int):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Duration duration, tad tadVar, fcxy fcxyVar) throws Throwable {
        tbi tbiVar;
        UUID uuid;
        if (fcxyVar instanceof tbi) {
            tbiVar = (tbi) fcxyVar;
            int i = tbiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tbiVar.c = i - Integer.MIN_VALUE;
            } else {
                tbiVar = new tbi(this, fcxyVar);
            }
        }
        Object objA = tbiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tbiVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (((aqls) this.g.b()).a()) {
                uuid = tadVar.e;
                UUID uuid2 = uuid;
                if (tadVar.a) {
                    if (uuid2 != null) {
                        tcd.d((tcd) this.a.b(), 7, enoq.UNEXPECTED_EXCEPTION, uuid2, null, 248);
                    }
                } else if (tadVar.b) {
                    if (uuid2 == null) {
                        ((eksl) d.j()).q("Could not retrieve session ID for logs, skipping getCustomD2DItem event logging");
                        tcd.d((tcd) this.a.b(), 7, enoq.MISSING_SESSION_ID, null, null, 248);
                    }
                    if (tadVar.c) {
                        tcd.e((tcd) this.a.b(), 7, d(duration), 0, 0, 0, uuid2, null, 220);
                    } else {
                        tcd tcdVar = (tcd) this.a.b();
                        enoq enoqVar = enoq.FAILED_TO_CREATE_BACKUP;
                        uuid2.getClass();
                        tcd.d(tcdVar, 7, enoqVar, uuid2, null, 248);
                    }
                }
                return fctx.a;
            }
            fcyh fcyhVarA = eicg.a(this.e);
            tbh tbhVar = new tbh(null, this);
            tbiVar.d = duration;
            tbiVar.e = tadVar;
            tbiVar.c = 1;
            objA = fdin.a(fcyhVarA, tbhVar, tbiVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tadVar = tbiVar.e;
            duration = tbiVar.d;
            fctl.b(objA);
        }
        uuid = (UUID) objA;
        UUID uuid22 = uuid;
        if (tadVar.a) {
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Duration duration, taf tafVar, fcxy fcxyVar) throws Throwable {
        tbk tbkVar;
        if (fcxyVar instanceof tbk) {
            tbkVar = (tbk) fcxyVar;
            int i = tbkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tbkVar.c = i - Integer.MIN_VALUE;
            } else {
                tbkVar = new tbk(this, fcxyVar);
            }
        }
        Object objA = tbkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tbkVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (tafVar.a) {
                if (tafVar.c) {
                    tcd tcdVar = (tcd) this.a.b();
                    Duration durationD = d(duration);
                    UUID uuid = tafVar.b;
                    uuid.getClass();
                    tcd.e(tcdVar, 4, durationD, 0, 0, 0, uuid, null, 220);
                }
                return fctx.a;
            }
            fcyh fcyhVarA = eicg.a(this.e);
            tbj tbjVar = new tbj(null, this);
            tbkVar.c = 1;
            objA = fdin.a(fcyhVarA, tbjVar, tbkVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        tcd.d((tcd) this.a.b(), 4, enoq.UNEXPECTED_EXCEPTION, (UUID) objA, null, 248);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Duration duration, UUID uuid, tag tagVar, fcxy fcxyVar) throws Throwable {
        tbl tblVar;
        taa taaVar;
        Exception exc;
        Duration duration2;
        taa taaVar2;
        taa taaVar3;
        if (fcxyVar instanceof tbl) {
            tblVar = (tbl) fcxyVar;
            int i = tblVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tblVar.c = i - Integer.MIN_VALUE;
            } else {
                tblVar = new tbl(this, fcxyVar);
            }
        }
        Object objA = tblVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tblVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (!tagVar.a) {
                tcd tcdVar = (tcd) this.a.b();
                enoq enoqVar = tagVar.b;
                if (enoqVar == null) {
                    enoqVar = enoq.UNKNOWN;
                }
                tcd.d(tcdVar, 2, enoqVar, uuid, null, 120);
                return fctx.a;
            }
            taaVar = new taa(null);
            try {
                tblVar.d = duration;
                tblVar.e = uuid;
                tblVar.f = taaVar;
                tblVar.c = 1;
                objA = fdin.a(eicg.a(this.e), new tbf(null), tblVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            } catch (Exception e) {
                exc = e;
                taa taaVar4 = taaVar;
                duration2 = duration;
                taaVar2 = taaVar4;
                ((eksl) ((eksl) d.j()).g(exc)).q("Failed to retrieve source DB state");
                taaVar3 = taaVar2;
                duration = duration2;
                tcd.e((tcd) this.a.b(), 2, d(duration), taaVar3.a, taaVar3.b, taaVar3.c, uuid, null, 64);
                return fctx.a;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            taaVar2 = tblVar.f;
            uuid = tblVar.e;
            duration2 = tblVar.d;
            try {
                fctl.b(objA);
                taaVar = taaVar2;
                duration = duration2;
            } catch (Exception e2) {
                exc = e2;
                ((eksl) ((eksl) d.j()).g(exc)).q("Failed to retrieve source DB state");
                taaVar3 = taaVar2;
                duration = duration2;
                tcd.e((tcd) this.a.b(), 2, d(duration), taaVar3.a, taaVar3.b, taaVar3.c, uuid, null, 64);
                return fctx.a;
            }
        }
        taaVar3 = (taa) objA;
        tcd.e((tcd) this.a.b(), 2, d(duration), taaVar3.a, taaVar3.b, taaVar3.c, uuid, null, 64);
        return fctx.a;
    }
}
