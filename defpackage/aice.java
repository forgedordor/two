package defpackage;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.time.Duration;
import j$.time.Instant;
import java.io.Closeable;
import java.io.File;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aice extends dbwk {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/restore/service/CustomD2DTargetServiceImpl");
    public final cmrp b;
    public final ahwe c;
    public final ahwd d;
    public final cogw e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fdjx i;
    public final ahzu j;
    private final Context k;
    private final ahtn l;
    private final fdjx m;
    private final fcyh n;
    private final aick o;
    private final fcsu p;
    private final fcsu q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aice(Context context, cmrp cmrpVar, ahtn ahtnVar, ahwe ahweVar, ahwd ahwdVar, fdjx fdjxVar, fcyh fcyhVar, cogw cogwVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fdjx fdjxVar2, aick aickVar, fcsu fcsuVar4, fcsu fcsuVar5, ahzv ahzvVar) {
        context.getClass();
        cmrpVar.getClass();
        ahtnVar.getClass();
        ahweVar.getClass();
        ahwdVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        cogwVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fdjxVar2.getClass();
        aickVar.getClass();
        fcsuVar5.getClass();
        this.k = context;
        this.b = cmrpVar;
        this.l = ahtnVar;
        this.c = ahweVar;
        this.d = ahwdVar;
        this.m = fdjxVar;
        this.n = fcyhVar;
        this.e = cogwVar;
        this.f = fcsuVar;
        this.g = fcsuVar2;
        this.h = fcsuVar3;
        this.i = fdjxVar2;
        this.o = aickVar;
        this.p = fcsuVar4;
        this.q = fcsuVar5;
        this.j = ahzvVar.a(a, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void j(fcsf fcsfVar, aibj aibjVar) {
        Exception exc = aibjVar.b;
        if (exc != null) {
            fcsfVar.b(exc);
        } else {
            fcsfVar.c(aibjVar.a);
            fcsfVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        aibp aibpVar;
        Object objPrevious;
        if (fcxyVar instanceof aibp) {
            aibpVar = (aibp) fcxyVar;
            int i = aibpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aibpVar.c = i - Integer.MIN_VALUE;
            } else {
                aibpVar = new aibp(this, fcxyVar);
            }
        }
        Object objI = aibpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aibpVar.c;
        if (i2 == 0) {
            fctl.b(objI);
            ahwd ahwdVar = this.d;
            aibpVar.c = 1;
            objI = ahwdVar.i(aibpVar);
            if (objI != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objI);
        List list = (List) objI;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            fcylVar = null;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (((ahto) objPrevious).b == aiba.D2D) {
                break;
            }
        }
        ahto ahtoVar = (ahto) objPrevious;
        if (ahtoVar != null) {
            return ahtoVar.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(evqs evqsVar, fcxy fcxyVar) throws Throwable {
        aibq aibqVar;
        Object obj;
        if (fcxyVar instanceof aibq) {
            aibqVar = (aibq) fcxyVar;
            int i = aibqVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aibqVar.d = i - Integer.MIN_VALUE;
            } else {
                aibqVar = new aibq(this, fcxyVar);
            }
        }
        Object objB = aibqVar.b;
        Object obj2 = fcyl.a;
        int i2 = aibqVar.d;
        if (i2 == 0) {
            fctl.b(objB);
            aibqVar.a = evqsVar;
            aibqVar.d = 1;
            objB = b(aibqVar);
            obj = evqsVar;
            if (objB == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = aibqVar.a;
            fctl.b(objB);
            obj = obj3;
        }
        UUID uuid = (UUID) objB;
        if (uuid == null) {
            this.j.k("No active executions found when getting last session id");
            return cobs.c((evqs) obj);
        }
        evqs evqsVar2 = (evqs) obj;
        if (evqsVar2.H()) {
            this.j.l("Passed in session id was empty, using last active restore execution session id %s", uuid);
            return uuid;
        }
        if (fdbq.f(uuid, cobs.c(evqsVar2))) {
            return cobs.c(evqsVar2);
        }
        this.j.m("Passed in session id %s does not match last active restore execution session id %s", cobs.c(evqsVar2).toString(), uuid);
        return uuid;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        aibw aibwVar;
        int i;
        int iIntValue;
        int i2;
        long j;
        int i3;
        UUID uuidRandomUUID;
        ahwe ahweVar;
        aiba aibaVar;
        evvp evvpVar;
        long j2;
        int i4;
        int i5;
        UUID uuid;
        if (fcxyVar instanceof aibw) {
            aibwVar = (aibw) fcxyVar;
            int i6 = aibwVar.f;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aibwVar.f = i6 - Integer.MIN_VALUE;
            } else {
                aibwVar = new aibw(this, fcxyVar);
            }
        }
        Object objA = aibwVar.d;
        fcyl fcylVar = fcyl.a;
        int i7 = aibwVar.f;
        try {
            if (i7 == 0) {
                fctl.b(objA);
                ahzu ahzuVar = this.j;
                ahzuVar.g("Starting handshake on target device");
                if (!((crnp) this.p.b()).d()) {
                    ahzuVar.g("Improved D2D backup and restore not enabled, not default SMS app");
                    enoq enoqVar = enoq.NOT_DEFAULT_SMS_APP;
                    UUID uuidRandomUUID2 = UUID.randomUUID();
                    uuidRandomUUID2.getClass();
                    return new aibk(enoqVar, uuidRandomUUID2, new aibj(dbxc.a, new IllegalStateException("not default SMS app")));
                }
                int i8 = cswl.a(this.k).b;
                fcyh fcyhVarA = eicg.a(this.n);
                aibt aibtVar = new aibt(null, this);
                aibwVar.a = i8;
                aibwVar.f = 1;
                Object objA2 = fdin.a(fcyhVarA, aibtVar, aibwVar);
                if (objA2 == fcylVar) {
                    return fcylVar;
                }
                i = i8;
                objA = objA2;
            } else {
                if (i7 != 1) {
                    if (i7 == 2) {
                        iIntValue = aibwVar.b;
                        i = aibwVar.a;
                        fctl.b(objA);
                        long jLongValue = ((Number) objA).longValue();
                        fcyh fcyhVarA2 = eicg.a(this.n);
                        aibv aibvVar = new aibv(null, this);
                        aibwVar.a = i;
                        aibwVar.b = iIntValue;
                        aibwVar.c = jLongValue;
                        aibwVar.f = 3;
                        objA = fdin.a(fcyhVarA2, aibvVar, aibwVar);
                        if (objA != fcylVar) {
                            int i9 = i;
                            i2 = iIntValue;
                            j = jLongValue;
                            i3 = i9;
                            evvp evvpVar2 = (evvp) objA;
                            uuidRandomUUID = UUID.randomUUID();
                            ahweVar = this.c;
                            uuidRandomUUID.getClass();
                            aibaVar = aiba.D2D;
                            aibwVar.g = evvpVar2;
                            aibwVar.h = uuidRandomUUID;
                            aibwVar.a = i3;
                            aibwVar.b = i2;
                            aibwVar.c = j;
                            aibwVar.f = 4;
                            if (ahweVar.f(uuidRandomUUID, aibaVar, aibwVar) != fcylVar) {
                            }
                        }
                        return fcylVar;
                    }
                    if (i7 != 3) {
                        if (i7 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j2 = aibwVar.c;
                        i4 = aibwVar.b;
                        i5 = aibwVar.a;
                        uuid = aibwVar.h;
                        evvpVar = aibwVar.g;
                        fctl.b(objA);
                        dbxo dbxoVar = (dbxo) dbxp.a.createBuilder();
                        dbxoVar.getClass();
                        dbxoVar.copyOnWrite();
                        dbxp dbxpVar = (dbxp) dbxoVar.instance;
                        dbxpVar.b |= 2;
                        dbxpVar.d = j2;
                        evvpVar.getClass();
                        dbxoVar.copyOnWrite();
                        dbxp dbxpVar2 = (dbxp) dbxoVar.instance;
                        dbxpVar2.c = evvpVar;
                        dbxpVar2.b |= 1;
                        long jA = this.c.a();
                        dbxoVar.copyOnWrite();
                        dbxp dbxpVar3 = (dbxp) dbxoVar.instance;
                        dbxpVar3.b |= 8;
                        dbxpVar3.f = jA;
                        dbxoVar.copyOnWrite();
                        dbxp dbxpVar4 = (dbxp) dbxoVar.instance;
                        dbxpVar4.b |= 4;
                        dbxpVar4.e = i4;
                        dbxoVar.copyOnWrite();
                        dbxp dbxpVar5 = (dbxp) dbxoVar.instance;
                        dbxpVar5.b |= 16;
                        dbxpVar5.g = true;
                        evsn evsnVarBuild = dbxoVar.build();
                        evsnVarBuild.getClass();
                        dbxm dbxmVar = (dbxm) dbxn.a.createBuilder();
                        dbxmVar.getClass();
                        dbxmVar.copyOnWrite();
                        dbxn dbxnVar = (dbxn) dbxmVar.instance;
                        dbxnVar.b |= 2;
                        dbxnVar.d = 150L;
                        dbxmVar.copyOnWrite();
                        dbxn dbxnVar2 = (dbxn) dbxmVar.instance;
                        dbxnVar2.b |= 1;
                        dbxnVar2.c = i5;
                        dbxmVar.copyOnWrite();
                        dbxn dbxnVar3 = (dbxn) dbxmVar.instance;
                        dbxnVar3.e = (dbxp) evsnVarBuild;
                        dbxnVar3.b |= 4;
                        uuid.getClass();
                        evqs evqsVarA = cobs.a(uuid);
                        dbxmVar.copyOnWrite();
                        dbxn dbxnVar4 = (dbxn) dbxmVar.instance;
                        dbxnVar4.b |= 8;
                        dbxnVar4.f = evqsVarA;
                        evsn evsnVarBuild2 = dbxmVar.build();
                        evsnVarBuild2.getClass();
                        dbxb dbxbVar = (dbxb) dbxc.a.createBuilder();
                        dbxbVar.copyOnWrite();
                        dbxc dbxcVar = (dbxc) dbxbVar.instance;
                        dbxcVar.c = (dbxn) evsnVarBuild2;
                        dbxcVar.b = 1;
                        evsn evsnVarBuild3 = dbxbVar.build();
                        evsnVarBuild3.getClass();
                        dbxc dbxcVar2 = (dbxc) evsnVarBuild3;
                        this.j.e("Finishing handshake on target device, response=%s", fczx.c(fczx.a, dbxcVar2.toByteArray()));
                        return new aibk(null, uuid, new aibj(dbxcVar2));
                    }
                    j = aibwVar.c;
                    i2 = aibwVar.b;
                    i3 = aibwVar.a;
                    fctl.b(objA);
                    evvp evvpVar22 = (evvp) objA;
                    uuidRandomUUID = UUID.randomUUID();
                    ahweVar = this.c;
                    uuidRandomUUID.getClass();
                    aibaVar = aiba.D2D;
                    aibwVar.g = evvpVar22;
                    aibwVar.h = uuidRandomUUID;
                    aibwVar.a = i3;
                    aibwVar.b = i2;
                    aibwVar.c = j;
                    aibwVar.f = 4;
                    if (ahweVar.f(uuidRandomUUID, aibaVar, aibwVar) != fcylVar) {
                        evvpVar = evvpVar22;
                        j2 = j;
                        i4 = i2;
                        i5 = i3;
                        uuid = uuidRandomUUID;
                        dbxo dbxoVar2 = (dbxo) dbxp.a.createBuilder();
                        dbxoVar2.getClass();
                        dbxoVar2.copyOnWrite();
                        dbxp dbxpVar6 = (dbxp) dbxoVar2.instance;
                        dbxpVar6.b |= 2;
                        dbxpVar6.d = j2;
                        evvpVar.getClass();
                        dbxoVar2.copyOnWrite();
                        dbxp dbxpVar22 = (dbxp) dbxoVar2.instance;
                        dbxpVar22.c = evvpVar;
                        dbxpVar22.b |= 1;
                        long jA2 = this.c.a();
                        dbxoVar2.copyOnWrite();
                        dbxp dbxpVar32 = (dbxp) dbxoVar2.instance;
                        dbxpVar32.b |= 8;
                        dbxpVar32.f = jA2;
                        dbxoVar2.copyOnWrite();
                        dbxp dbxpVar42 = (dbxp) dbxoVar2.instance;
                        dbxpVar42.b |= 4;
                        dbxpVar42.e = i4;
                        dbxoVar2.copyOnWrite();
                        dbxp dbxpVar52 = (dbxp) dbxoVar2.instance;
                        dbxpVar52.b |= 16;
                        dbxpVar52.g = true;
                        evsn evsnVarBuild4 = dbxoVar2.build();
                        evsnVarBuild4.getClass();
                        dbxm dbxmVar2 = (dbxm) dbxn.a.createBuilder();
                        dbxmVar2.getClass();
                        dbxmVar2.copyOnWrite();
                        dbxn dbxnVar5 = (dbxn) dbxmVar2.instance;
                        dbxnVar5.b |= 2;
                        dbxnVar5.d = 150L;
                        dbxmVar2.copyOnWrite();
                        dbxn dbxnVar22 = (dbxn) dbxmVar2.instance;
                        dbxnVar22.b |= 1;
                        dbxnVar22.c = i5;
                        dbxmVar2.copyOnWrite();
                        dbxn dbxnVar32 = (dbxn) dbxmVar2.instance;
                        dbxnVar32.e = (dbxp) evsnVarBuild4;
                        dbxnVar32.b |= 4;
                        uuid.getClass();
                        evqs evqsVarA2 = cobs.a(uuid);
                        dbxmVar2.copyOnWrite();
                        dbxn dbxnVar42 = (dbxn) dbxmVar2.instance;
                        dbxnVar42.b |= 8;
                        dbxnVar42.f = evqsVarA2;
                        evsn evsnVarBuild22 = dbxmVar2.build();
                        evsnVarBuild22.getClass();
                        dbxb dbxbVar2 = (dbxb) dbxc.a.createBuilder();
                        dbxbVar2.copyOnWrite();
                        dbxc dbxcVar3 = (dbxc) dbxbVar2.instance;
                        dbxcVar3.c = (dbxn) evsnVarBuild22;
                        dbxcVar3.b = 1;
                        evsn evsnVarBuild32 = dbxbVar2.build();
                        evsnVarBuild32.getClass();
                        dbxc dbxcVar22 = (dbxc) evsnVarBuild32;
                        this.j.e("Finishing handshake on target device, response=%s", fczx.c(fczx.a, dbxcVar22.toByteArray()));
                        return new aibk(null, uuid, new aibj(dbxcVar22));
                    }
                    return fcylVar;
                }
                int i10 = aibwVar.a;
                fctl.b(objA);
                i = i10;
            }
            iIntValue = ((Number) objA).intValue();
            fcyh fcyhVarA3 = eicg.a(this.n);
            aibu aibuVar = new aibu(null, this);
            aibwVar.a = i;
            aibwVar.b = iIntValue;
            aibwVar.f = 2;
            objA = fdin.a(fcyhVarA3, aibuVar, aibwVar);
            if (objA != fcylVar) {
                long jLongValue2 = ((Number) objA).longValue();
                fcyh fcyhVarA22 = eicg.a(this.n);
                aibv aibvVar2 = new aibv(null, this);
                aibwVar.a = i;
                aibwVar.b = iIntValue;
                aibwVar.c = jLongValue2;
                aibwVar.f = 3;
                objA = fdin.a(fcyhVarA22, aibvVar2, aibwVar);
                if (objA != fcylVar) {
                }
            }
            return fcylVar;
        } catch (Exception e) {
            this.j.n(e, "Exception found during target handshake.");
            enoq enoqVar2 = enoq.UNEXPECTED_EXCEPTION;
            UUID uuidRandomUUID3 = UUID.randomUUID();
            uuidRandomUUID3.getClass();
            return new aibk(enoqVar2, uuidRandomUUID3, new aibj(dbxc.a, e));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x0113 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: long */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r1v0, types: [dbwf] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ParcelFileDescriptor parcelFileDescriptor, dbwf dbwfVar, UUID uuid, fcxy fcxyVar) throws Throwable {
        aibx aibxVar;
        szf szfVar;
        UUID uuid2;
        long j;
        boolean z;
        long j2 = dbwfVar;
        if (fcxyVar instanceof aibx) {
            aibxVar = (aibx) fcxyVar;
            int i = aibxVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aibxVar.d = i - Integer.MIN_VALUE;
            } else {
                aibxVar = new aibx(this, fcxyVar);
            }
        }
        Object objB = aibxVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = aibxVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objB);
                dbxg dbxgVar = j2.c == 3 ? (dbxg) j2.d : dbxg.a;
                dbxe dbxeVar = dbxgVar.c == 2 ? (dbxe) dbxgVar.d : dbxe.a;
                dbxeVar.getClass();
                long j3 = dbxeVar.c;
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleD2d");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(cqnc.v, String.valueOf(j3));
                ekrdVar.V(10, TimeUnit.SECONDS);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/restore/service/CustomD2DTargetServiceImpl", "restoreAttachment", 496, "CustomD2DTargetServiceImpl.kt")).q("Copying attachment to restore directory");
                szf szfVar2 = new szf(j3, new MessageIdType(dbxeVar.d), j2.f, null);
                try {
                    ahtn ahtnVar = this.l;
                    aibxVar.e = uuid;
                    aibxVar.f = szfVar2;
                    aibxVar.a = j3;
                    aibxVar.d = 1;
                    objB = ahtnVar.b(uuid, szfVar2, parcelFileDescriptor, aibxVar);
                    if (objB != fcylVar) {
                        szfVar = szfVar2;
                        uuid2 = uuid;
                        j = j3;
                    }
                    return fcylVar;
                } catch (ahwf unused) {
                    j2 = j3;
                    ahzu ahzuVar = this.j;
                    ekrz ekrzVar = cqnc.v;
                    ekrzVar.getClass();
                    ahzuVar.q(ekrzVar, String.valueOf(j2), "Copying attachment to restore directory failed");
                    return false;
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j4 = aibxVar.a;
                fctl.b(objB);
                z = true;
                return Boolean.valueOf(z);
            }
            j = aibxVar.a;
            szfVar = aibxVar.f;
            uuid2 = aibxVar.e;
            fctl.b(objB);
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleD2d");
            ekrd ekrdVar2 = (ekrd) ekrwVarH2;
            ekrdVar2.X(cqnc.v, String.valueOf(j));
            ekrdVar2.V(10, TimeUnit.SECONDS);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/restore/service/CustomD2DTargetServiceImpl", "restoreAttachment", 518, "CustomD2DTargetServiceImpl.kt")).q("Copying attachment to restore directory succeeded, requesting attachment restore");
            ahwe ahweVar = this.c;
            File file = new File((String) objB);
            aibxVar.e = null;
            aibxVar.f = null;
            aibxVar.a = j;
            aibxVar.d = 2;
            if (ahweVar.g(uuid2, file, szfVar, aibxVar) != fcylVar) {
                z = true;
                return Boolean.valueOf(z);
            }
            return fcylVar;
        } catch (ahwf unused2) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:253:0x002f */
    /* JADX DEBUG: Type inference failed for r1v31. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v55. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0420, code lost:
    
        if (r3.b(r0, r8) != r9) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x04e6, code lost:
    
        if (r0 != r9) goto L217;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0307 A[Catch: all -> 0x03bb, TryCatch #6 {all -> 0x03bb, blocks: (B:143:0x0376, B:145:0x039e, B:119:0x02fd, B:121:0x0307, B:123:0x030e, B:125:0x0312, B:127:0x0319, B:129:0x0321, B:130:0x0323, B:132:0x0327, B:126:0x0317, B:122:0x030c), top: B:253:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x030c A[Catch: all -> 0x03bb, TryCatch #6 {all -> 0x03bb, blocks: (B:143:0x0376, B:145:0x039e, B:119:0x02fd, B:121:0x0307, B:123:0x030e, B:125:0x0312, B:127:0x0319, B:129:0x0321, B:130:0x0323, B:132:0x0327, B:126:0x0317, B:122:0x030c), top: B:253:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0312 A[Catch: all -> 0x03bb, TryCatch #6 {all -> 0x03bb, blocks: (B:143:0x0376, B:145:0x039e, B:119:0x02fd, B:121:0x0307, B:123:0x030e, B:125:0x0312, B:127:0x0319, B:129:0x0321, B:130:0x0323, B:132:0x0327, B:126:0x0317, B:122:0x030c), top: B:253:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0317 A[Catch: all -> 0x03bb, TryCatch #6 {all -> 0x03bb, blocks: (B:143:0x0376, B:145:0x039e, B:119:0x02fd, B:121:0x0307, B:123:0x030e, B:125:0x0312, B:127:0x0319, B:129:0x0321, B:130:0x0323, B:132:0x0327, B:126:0x0317, B:122:0x030c), top: B:253:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0321 A[Catch: all -> 0x03bb, TryCatch #6 {all -> 0x03bb, blocks: (B:143:0x0376, B:145:0x039e, B:119:0x02fd, B:121:0x0307, B:123:0x030e, B:125:0x0312, B:127:0x0319, B:129:0x0321, B:130:0x0323, B:132:0x0327, B:126:0x0317, B:122:0x030c), top: B:253:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0327 A[Catch: all -> 0x03bb, TRY_LEAVE, TryCatch #6 {all -> 0x03bb, blocks: (B:143:0x0376, B:145:0x039e, B:119:0x02fd, B:121:0x0307, B:123:0x030e, B:125:0x0312, B:127:0x0319, B:129:0x0321, B:130:0x0323, B:132:0x0327, B:126:0x0317, B:122:0x030c), top: B:253:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x039e A[Catch: all -> 0x03bb, TRY_LEAVE, TryCatch #6 {all -> 0x03bb, blocks: (B:143:0x0376, B:145:0x039e, B:119:0x02fd, B:121:0x0307, B:123:0x030e, B:125:0x0312, B:127:0x0319, B:129:0x0321, B:130:0x0323, B:132:0x0327, B:126:0x0317, B:122:0x030c), top: B:253:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03a8 A[Catch: all -> 0x00bf, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x00bf, blocks: (B:14:0x0060, B:176:0x0446, B:180:0x045f, B:182:0x046e, B:184:0x0475, B:191:0x0483, B:187:0x047c, B:183:0x0473, B:17:0x0080, B:171:0x0423, B:20:0x009c, B:161:0x03e5, B:166:0x03f3, B:168:0x0408, B:23:0x00b9, B:149:0x03a8), top: B:253:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03c9 A[Catch: all -> 0x049e, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x049e, blocks: (B:158:0x03c9, B:163:0x03e8), top: B:259:0x03c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03e8 A[Catch: all -> 0x049e, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x049e, blocks: (B:158:0x03c9, B:163:0x03e8), top: B:259:0x03c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03f3 A[Catch: all -> 0x00bf, TRY_ENTER, TryCatch #9 {all -> 0x00bf, blocks: (B:14:0x0060, B:176:0x0446, B:180:0x045f, B:182:0x046e, B:184:0x0475, B:191:0x0483, B:187:0x047c, B:183:0x0473, B:17:0x0080, B:171:0x0423, B:20:0x009c, B:161:0x03e5, B:166:0x03f3, B:168:0x0408, B:23:0x00b9, B:149:0x03a8), top: B:253:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x046e A[Catch: all -> 0x00bf, TryCatch #9 {all -> 0x00bf, blocks: (B:14:0x0060, B:176:0x0446, B:180:0x045f, B:182:0x046e, B:184:0x0475, B:191:0x0483, B:187:0x047c, B:183:0x0473, B:17:0x0080, B:171:0x0423, B:20:0x009c, B:161:0x03e5, B:166:0x03f3, B:168:0x0408, B:23:0x00b9, B:149:0x03a8), top: B:253:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0473 A[Catch: all -> 0x00bf, TryCatch #9 {all -> 0x00bf, blocks: (B:14:0x0060, B:176:0x0446, B:180:0x045f, B:182:0x046e, B:184:0x0475, B:191:0x0483, B:187:0x047c, B:183:0x0473, B:17:0x0080, B:171:0x0423, B:20:0x009c, B:161:0x03e5, B:166:0x03f3, B:168:0x0408, B:23:0x00b9, B:149:0x03a8), top: B:253:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0225 A[Catch: Exception -> 0x04b1, TRY_ENTER, TryCatch #8 {Exception -> 0x04b1, blocks: (B:49:0x013f, B:51:0x016c, B:53:0x0171, B:59:0x0197, B:61:0x019d, B:63:0x01a1, B:64:0x01a3, B:66:0x01a7, B:68:0x01ae, B:70:0x01b6, B:76:0x01e0, B:78:0x01e4, B:79:0x01e6, B:81:0x01ea, B:83:0x01f1, B:85:0x01fb, B:82:0x01ef, B:67:0x01ac, B:91:0x0225, B:93:0x0229, B:95:0x024e, B:97:0x0252, B:98:0x0254, B:100:0x0258, B:102:0x025f, B:104:0x026d, B:105:0x026f, B:101:0x025d, B:94:0x0231), top: B:260:0x013f }] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v56, types: [int] */
    /* JADX WARN: Type inference failed for: r1v85 */
    /* JADX WARN: Type inference failed for: r1v86 */
    /* JADX WARN: Type inference failed for: r24v0, types: [aice, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v69, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v75 */
    /* JADX WARN: Type inference failed for: r5v76 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(dbxr dbxrVar, fbog fbogVar, fcxy fcxyVar) throws Throwable {
        aica aicaVar;
        Throwable th;
        Exception exc;
        dbxr dbxrVar2;
        ?? r15;
        ParcelFileDescriptor parcelFileDescriptor;
        dbwf dbwfVar;
        evqs evqsVar;
        dbxl dbxlVar;
        Closeable closeable;
        dbxr dbxrVar3;
        dbxl dbxlVar2;
        fdci fdciVar;
        dbwf dbwfVar2;
        boolean z;
        Closeable closeable2;
        boolean z2;
        fdci fdciVar2;
        dbwf dbwfVar3;
        boolean z3;
        evqs evqsVar2;
        Closeable closeable3;
        Closeable closeable4;
        dbwf dbwfVar4;
        fdci fdciVar3;
        evqs evqsVar3;
        boolean z4;
        enoq enoqVar;
        aibj aibjVar;
        enoq enoqVar2;
        aibj aibjVar2;
        dbxr dbxrVar4;
        boolean zBooleanValue;
        dbxl dbxlVarB;
        ?? r1;
        enoq enoqVar3;
        Object objA;
        dbxr dbxrVar5;
        fdci fdciVar4;
        evqs evqsVar4;
        boolean z5;
        dbxr dbxrVar6;
        dbwf dbwfVar5;
        UUID uuidC;
        Closeable closeable5;
        fdci fdciVar5;
        dbxr dbxrVar7;
        Closeable closeable6;
        int i;
        UUID uuid;
        UUID uuid2;
        int i2;
        dbxr dbxrVar8;
        Closeable closeable7;
        int i3;
        enoq enoqVar4;
        dbxr dbxrVar9;
        Closeable closeable8;
        int i4;
        ahwe ahweVar;
        dbxr dbxrVar10;
        int i5;
        dbxr dbxrVar11 = dbxrVar;
        ?? r4 = "BugleD2d";
        if (fcxyVar instanceof aica) {
            aicaVar = (aica) fcxyVar;
            int i6 = aicaVar.j;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aicaVar.j = i6 - Integer.MIN_VALUE;
            } else {
                aicaVar = new aica(this, fcxyVar);
            }
        }
        aica aicaVar2 = aicaVar;
        Object objC = aicaVar2.h;
        fcyl fcylVar = fcyl.a;
        ?? r5 = aicaVar2.j;
        try {
            try {
                try {
                    try {
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                            r15 = "CustomD2DTargetServiceImpl.kt";
                            closeable = r5;
                        }
                    } catch (Exception e) {
                        exc = e;
                        dbxrVar2 = r4;
                    }
                } catch (Exception e2) {
                    exc = e2;
                    dbxrVar2 = r15;
                }
                switch (r5) {
                    case 0:
                        fctl.b(objC);
                        try {
                            ekrg ekrgVar = a;
                            ekrw ekrwVarG = ekrgVar.g();
                            ekrz ekrzVar = eksq.a;
                            ekrwVarG.X(ekrzVar, "BugleD2d");
                            ekrd ekrdVar = (ekrd) ekrwVarG;
                            ekrdVar.V(1, TimeUnit.SECONDS);
                            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/restore/service/CustomD2DTargetServiceImpl", "restoreCustomD2DItemInternal", 264, "CustomD2DTargetServiceImpl.kt")).t("Starting to restore items on target device, request=%s", fczx.c(fczx.a, dbxrVar11.toByteArray()));
                            boolean z6 = dbxrVar11.d;
                            if (z6 || (dbxrVar11.b & 1) != 0) {
                                if ((dbxrVar11.b & 1) == 0) {
                                    if (dbxrVar11.d) {
                                        this.j.g("Starting to restore last item on target device");
                                    } else {
                                        ekrw ekrwVarH = ekrgVar.h();
                                        ekrwVarH.X(ekrzVar, "BugleD2d");
                                        ekrd ekrdVar2 = (ekrd) ekrwVarH;
                                        ekrdVar2.V(10, TimeUnit.SECONDS);
                                        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/restore/service/CustomD2DTargetServiceImpl", "restoreCustomD2DItemInternal", 310, "CustomD2DTargetServiceImpl.kt")).q("Starting to restore item on target device");
                                    }
                                    dbwf dbwfVar6 = dbxrVar11.c;
                                    if (dbwfVar6 == null) {
                                        dbwfVar6 = dbwf.a;
                                    }
                                    evqs evqsVar5 = (dbwfVar6.c == 3 ? (dbxg) dbwfVar6.d : dbxg.a).e;
                                    evqsVar5.getClass();
                                    fdciVar = new fdci();
                                    dbwf dbwfVar7 = dbxrVar11.c;
                                    if (dbwfVar7 == null) {
                                        dbwfVar7 = dbwf.a;
                                    }
                                    dbwfVar2 = dbwfVar7;
                                    dbwfVar2.getClass();
                                    fbogVar.getClass();
                                    esum esumVar = dbwd.a;
                                    esumVar.getClass();
                                    ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) esun.a(esumVar, fbogVar);
                                    try {
                                        if (!z6 && parcelFileDescriptor2 == null) {
                                            this.j.g("ParcelFileDescriptor for restore item is null");
                                            dbxs dbxsVar = (dbxs) dbxt.a.createBuilder();
                                            dbxsVar.copyOnWrite();
                                            dbxt dbxtVar = (dbxt) dbxsVar.instance;
                                            dbxtVar.b |= 1;
                                            dbxtVar.c = false;
                                            evsn evsnVarBuild = dbxsVar.build();
                                            evsnVarBuild.getClass();
                                            return new aibm(enoq.EMPTY_PFD, cobs.c(evqsVar5), new aibj((dbxt) evsnVarBuild), null, 34);
                                        }
                                        z = false;
                                        int i7 = dbwfVar2.c;
                                        if ((i7 == 3 ? (dbxg) dbwfVar2.d : dbxg.a).c == 1) {
                                            fcyh fcyhVarA = eicg.a(this.n);
                                            aicb aicbVar = new aicb(null, this, parcelFileDescriptor2, dbwfVar2, evqsVar5);
                                            aicaVar2.k = dbxrVar11;
                                            aicaVar2.a = evqsVar5;
                                            aicaVar2.b = fdciVar;
                                            aicaVar2.c = dbwfVar2;
                                            aicaVar2.d = parcelFileDescriptor2;
                                            aicaVar2.e = z6;
                                            aicaVar2.j = 4;
                                            objC = fdin.a(fcyhVarA, aicbVar, aicaVar2);
                                            if (objC != fcylVar) {
                                                closeable4 = parcelFileDescriptor2;
                                                dbwfVar4 = dbwfVar2;
                                                fdciVar3 = fdciVar;
                                                evqsVar3 = evqsVar5;
                                                z4 = z6;
                                                zBooleanValue = ((Boolean) objC).booleanValue();
                                                dbxg dbxgVar = dbwfVar4.c != 3 ? (dbxg) dbwfVar4.d : dbxg.a;
                                                dbxlVarB = dbxl.b((dbxgVar.c != 1 ? (dbxj) dbxgVar.d : dbxj.a).f);
                                                if (dbxlVarB == null) {
                                                    dbxlVarB = dbxl.UNRECOGNIZED;
                                                }
                                                fdciVar3.a = dbxlVarB;
                                                if (zBooleanValue) {
                                                    boolean z7 = z4;
                                                    r1 = zBooleanValue;
                                                    dbwfVar3 = dbwfVar4;
                                                    z2 = z7;
                                                    fdciVar2 = fdciVar3;
                                                    enoqVar3 = enoq.BACKUP_DB_COPY_FAILED;
                                                    evqs evqsVar6 = evqsVar3;
                                                    closeable2 = closeable4;
                                                    evqsVar5 = evqsVar6;
                                                    try {
                                                        if (z2) {
                                                            aicaVar2.k = dbxrVar11;
                                                            aicaVar2.a = fdciVar2;
                                                            aicaVar2.b = dbwfVar3;
                                                            aicaVar2.c = closeable2;
                                                            aicaVar2.d = enoqVar3;
                                                            aicaVar2.e = true;
                                                            aicaVar2.g = r1;
                                                            aicaVar2.j = 7;
                                                            Object objC2 = c(evqsVar5, aicaVar2);
                                                            if (objC2 != fcylVar) {
                                                                dbxrVar7 = dbxrVar11;
                                                                dbwfVar5 = dbwfVar3;
                                                                objC = objC2;
                                                                closeable6 = closeable2;
                                                                fdciVar5 = fdciVar2;
                                                                i2 = r1;
                                                                uuidC = (UUID) objC;
                                                                i = i2;
                                                                closeable5 = closeable6;
                                                                dbxrVar6 = dbxrVar7;
                                                                if (z2) {
                                                                    this.j.g("Last restore item received");
                                                                    if (((arjl) this.q.b()).a()) {
                                                                        aick aickVar = this.o;
                                                                        aicaVar2.k = dbxrVar6;
                                                                        aicaVar2.a = fdciVar5;
                                                                        aicaVar2.b = dbwfVar5;
                                                                        aicaVar2.c = closeable5;
                                                                        aicaVar2.d = enoqVar3;
                                                                        aicaVar2.l = uuidC;
                                                                        aicaVar2.g = i;
                                                                        aicaVar2.j = 8;
                                                                        break;
                                                                    }
                                                                    uuid2 = uuidC;
                                                                    i4 = i;
                                                                    closeable8 = closeable5;
                                                                    dbxrVar9 = dbxrVar6;
                                                                    ahweVar = this.c;
                                                                    aicaVar2.k = dbxrVar9;
                                                                    aicaVar2.a = fdciVar5;
                                                                    aicaVar2.b = dbwfVar5;
                                                                    aicaVar2.c = closeable8;
                                                                    aicaVar2.d = enoqVar3;
                                                                    aicaVar2.l = uuid2;
                                                                    aicaVar2.g = i4;
                                                                    aicaVar2.j = 9;
                                                                    if (ahweVar.b(uuid2, aiaf.COMPLETE_SUCCESS, aicaVar2) != fcylVar) {
                                                                        uuid = uuid2;
                                                                        i3 = i4;
                                                                        closeable7 = closeable8;
                                                                        dbxrVar8 = dbxrVar9;
                                                                        enoqVar4 = enoqVar3;
                                                                        i5 = i3;
                                                                        r5 = closeable7;
                                                                        dbxrVar10 = dbxrVar8;
                                                                    }
                                                                } else {
                                                                    uuid = uuidC;
                                                                    i3 = i;
                                                                    closeable7 = closeable5;
                                                                    dbxrVar8 = dbxrVar6;
                                                                    enoqVar4 = enoqVar3;
                                                                    i5 = i3;
                                                                    r5 = closeable7;
                                                                    dbxrVar10 = dbxrVar8;
                                                                }
                                                            }
                                                        } else {
                                                            dbxrVar6 = dbxrVar11;
                                                            dbwfVar5 = dbwfVar3;
                                                            uuidC = cobs.c(evqsVar5);
                                                            closeable5 = closeable2;
                                                            fdciVar5 = fdciVar2;
                                                            i = r1;
                                                            if (z2) {
                                                            }
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        r15 = dbxrVar11;
                                                        closeable = closeable2;
                                                        try {
                                                            throw th;
                                                        } catch (Throwable th4) {
                                                            fczl.a(closeable, th);
                                                            throw th4;
                                                        }
                                                    }
                                                } else {
                                                    boolean z8 = z4;
                                                    z3 = zBooleanValue;
                                                    dbwfVar3 = dbwfVar4;
                                                    z2 = z8;
                                                    evqs evqsVar7 = evqsVar3;
                                                    closeable2 = closeable4;
                                                    evqsVar5 = evqsVar7;
                                                    fdciVar2 = fdciVar3;
                                                    enoqVar3 = null;
                                                    r1 = z3;
                                                    if (z2) {
                                                    }
                                                }
                                            }
                                        } else {
                                            if ((i7 == 3 ? (dbxg) dbwfVar2.d : dbxg.a).c == 2) {
                                                fcyh fcyhVarA2 = eicg.a(this.n);
                                                aicc aiccVar = new aicc(null, this, parcelFileDescriptor2, dbwfVar2, evqsVar5);
                                                aicaVar2.k = dbxrVar11;
                                                aicaVar2.a = evqsVar5;
                                                aicaVar2.b = fdciVar;
                                                aicaVar2.c = dbwfVar2;
                                                aicaVar2.d = parcelFileDescriptor2;
                                                aicaVar2.e = z6;
                                                aicaVar2.j = 5;
                                                objC = fdin.a(fcyhVarA2, aiccVar, aicaVar2);
                                                if (objC != fcylVar) {
                                                    evqsVar2 = evqsVar5;
                                                    closeable3 = parcelFileDescriptor2;
                                                    z2 = z6;
                                                    boolean zBooleanValue2 = ((Boolean) objC).booleanValue();
                                                    UUID uuidC2 = cobs.c(evqsVar2);
                                                    aicaVar2.k = dbxrVar11;
                                                    aicaVar2.a = evqsVar2;
                                                    aicaVar2.b = fdciVar;
                                                    aicaVar2.c = dbwfVar2;
                                                    aicaVar2.d = closeable3;
                                                    aicaVar2.e = z2;
                                                    aicaVar2.f = zBooleanValue2;
                                                    aicaVar2.j = 6;
                                                    objA = this.o.a(uuidC2, new aibn(this), aicaVar2);
                                                    if (objA != fcylVar) {
                                                        objA = fctx.a;
                                                    }
                                                    if (objA != fcylVar) {
                                                        dbxrVar5 = dbxrVar11;
                                                        fdciVar4 = fdciVar;
                                                        evqsVar4 = evqsVar2;
                                                        z5 = zBooleanValue2;
                                                        if (z5) {
                                                            dbwf dbwfVar8 = dbwfVar2;
                                                            enoqVar3 = enoq.ATTACHMENT_COPY_FAILED;
                                                            dbwfVar3 = dbwfVar8;
                                                            evqs evqsVar8 = evqsVar4;
                                                            closeable2 = closeable3;
                                                            evqsVar5 = evqsVar8;
                                                            fdciVar2 = fdciVar4;
                                                            dbxrVar11 = dbxrVar5;
                                                            r1 = z5;
                                                            if (z2) {
                                                            }
                                                        } else {
                                                            evqs evqsVar9 = evqsVar4;
                                                            closeable2 = closeable3;
                                                            evqsVar5 = evqsVar9;
                                                            dbwfVar3 = dbwfVar2;
                                                            fdciVar2 = fdciVar4;
                                                            dbxrVar11 = dbxrVar5;
                                                            z3 = z5;
                                                            enoqVar3 = null;
                                                            r1 = z3;
                                                            if (z2) {
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                closeable2 = parcelFileDescriptor2;
                                                z2 = z6;
                                                fdciVar2 = fdciVar;
                                                dbwfVar3 = dbwfVar2;
                                                z3 = true;
                                                enoqVar3 = null;
                                                r1 = z3;
                                                if (z2) {
                                                }
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        parcelFileDescriptor = parcelFileDescriptor2;
                                        r15 = dbxrVar11;
                                        closeable = parcelFileDescriptor;
                                        throw th;
                                    }
                                } else {
                                    dbwf dbwfVar9 = dbxrVar11.c;
                                    if (dbwfVar9 == null) {
                                        dbwfVar9 = dbwf.a;
                                    }
                                    if ((dbwfVar9.c == 3 ? (dbxg) dbwfVar9.d : dbxg.a).e.H()) {
                                        enoqVar2 = enoq.SESSION_ID_EMPTY;
                                        aibjVar2 = new aibj(dbxt.a);
                                        aicaVar2.k = dbxrVar11;
                                        aicaVar2.a = enoqVar2;
                                        aicaVar2.b = aibjVar2;
                                        aicaVar2.j = 2;
                                        objC = b(aicaVar2);
                                        if (objC != fcylVar) {
                                            return new aibm(enoqVar2, (UUID) objC, aibjVar2, null, 34);
                                        }
                                    } else {
                                        dbwf dbwfVar10 = dbxrVar11.c;
                                        if (dbwfVar10 == null) {
                                            dbwfVar10 = dbwf.a;
                                        }
                                        if ((dbwfVar10.c == 3 ? (dbxg) dbwfVar10.d : dbxg.a).e.d() != 16) {
                                            enoqVar = enoq.UNEXPECTED_SESSION_ID_BYTE_LENGTH;
                                            aibjVar = new aibj(dbxt.a);
                                            aicaVar2.k = dbxrVar11;
                                            aicaVar2.a = enoqVar;
                                            aicaVar2.b = aibjVar;
                                            aicaVar2.j = 3;
                                            objC = b(aicaVar2);
                                            if (objC != fcylVar) {
                                                return new aibm(enoqVar, (UUID) objC, aibjVar, null, 34);
                                            }
                                        }
                                    }
                                }
                                dbxs dbxsVar2 = (dbxs) dbxt.a.createBuilder();
                                dbxsVar2.copyOnWrite();
                                dbxt dbxtVar2 = (dbxt) dbxsVar2.instance;
                                dbxtVar2.b |= 1;
                                boolean z9 = 1 == i5 ? z : true;
                                dbxtVar2.c = z9;
                                evsn evsnVarBuild2 = dbxsVar2.build();
                                evsnVarBuild2.getClass();
                                aibm aibmVar = new aibm(z9, ((dbwfVar5.c != 3 ? (dbxg) dbwfVar5.d : dbxg.a).c == 1 || dbxrVar10.d) ? true : z, enoqVar4, uuid, new aibj((dbxt) evsnVarBuild2), (dbxl) fdciVar5.a);
                                fczl.a(r5, null);
                                return aibmVar;
                            }
                            aicaVar2.k = dbxrVar11;
                            aicaVar2.j = 1;
                            objC = b(aicaVar2);
                            if (objC != fcylVar) {
                                dbxrVar4 = dbxrVar11;
                                return new aibm(enoq.MISSING_ITEM_METADATA, (UUID) objC, new aibj(dbxt.a), null, 34);
                            }
                        } catch (Exception e3) {
                            exc = e3;
                            dbxrVar2 = dbxrVar11;
                            this.j.n(exc, "Exception found while retrieving custom D2D item from the target.");
                            dbwfVar = dbxrVar2.c;
                            if (dbwfVar == null) {
                            }
                            evqsVar = (dbwfVar.c != 3 ? (dbxg) dbwfVar.d : dbxg.a).e;
                            evqsVar.getClass();
                            aicaVar2.k = dbxrVar2;
                            aicaVar2.a = exc;
                            aicaVar2.b = evqsVar;
                            dbxlVar = null;
                            aicaVar2.c = null;
                            aicaVar2.d = null;
                            aicaVar2.l = null;
                            aicaVar2.j = 10;
                            objC = c(evqsVar, aicaVar2);
                            dbxrVar3 = dbxrVar2;
                            break;
                        }
                        return fcylVar;
                    case 1:
                        dbxrVar4 = aicaVar2.k;
                        try {
                            fctl.b(objC);
                            return new aibm(enoq.MISSING_ITEM_METADATA, (UUID) objC, new aibj(dbxt.a), null, 34);
                        } catch (Exception e4) {
                            exc = e4;
                            dbxrVar2 = dbxrVar4;
                            this.j.n(exc, "Exception found while retrieving custom D2D item from the target.");
                            dbwfVar = dbxrVar2.c;
                            if (dbwfVar == null) {
                                dbwfVar = dbwf.a;
                            }
                            evqsVar = (dbwfVar.c != 3 ? (dbxg) dbwfVar.d : dbxg.a).e;
                            evqsVar.getClass();
                            aicaVar2.k = dbxrVar2;
                            aicaVar2.a = exc;
                            aicaVar2.b = evqsVar;
                            dbxlVar = null;
                            aicaVar2.c = null;
                            aicaVar2.d = null;
                            aicaVar2.l = null;
                            aicaVar2.j = 10;
                            objC = c(evqsVar, aicaVar2);
                            dbxrVar3 = dbxrVar2;
                            break;
                        }
                    case 2:
                        aibjVar2 = (aibj) aicaVar2.b;
                        enoqVar2 = (enoq) aicaVar2.a;
                        dbxr dbxrVar12 = aicaVar2.k;
                        fctl.b(objC);
                        return new aibm(enoqVar2, (UUID) objC, aibjVar2, null, 34);
                    case 3:
                        aibjVar = (aibj) aicaVar2.b;
                        enoqVar = (enoq) aicaVar2.a;
                        dbxr dbxrVar13 = aicaVar2.k;
                        fctl.b(objC);
                        return new aibm(enoqVar, (UUID) objC, aibjVar, null, 34);
                    case 4:
                        z4 = aicaVar2.e;
                        closeable4 = (Closeable) aicaVar2.d;
                        dbwfVar4 = (dbwf) aicaVar2.c;
                        fdciVar3 = (fdci) aicaVar2.b;
                        evqs evqsVar10 = (evqs) aicaVar2.a;
                        dbxr dbxrVar14 = aicaVar2.k;
                        fctl.b(objC);
                        evqsVar3 = evqsVar10;
                        dbxrVar11 = dbxrVar14;
                        z = false;
                        zBooleanValue = ((Boolean) objC).booleanValue();
                        if (dbwfVar4.c != 3) {
                        }
                        dbxlVarB = dbxl.b((dbxgVar.c != 1 ? (dbxj) dbxgVar.d : dbxj.a).f);
                        if (dbxlVarB == null) {
                        }
                        fdciVar3.a = dbxlVarB;
                        if (zBooleanValue) {
                        }
                        break;
                    case 5:
                        boolean z10 = aicaVar2.e;
                        closeable3 = (Closeable) aicaVar2.d;
                        dbwf dbwfVar11 = (dbwf) aicaVar2.c;
                        fdci fdciVar6 = (fdci) aicaVar2.b;
                        evqs evqsVar11 = (evqs) aicaVar2.a;
                        dbxr dbxrVar15 = aicaVar2.k;
                        fctl.b(objC);
                        z2 = z10;
                        evqsVar2 = evqsVar11;
                        dbxrVar11 = dbxrVar15;
                        fdciVar = fdciVar6;
                        dbwfVar2 = dbwfVar11;
                        z = false;
                        boolean zBooleanValue22 = ((Boolean) objC).booleanValue();
                        UUID uuidC22 = cobs.c(evqsVar2);
                        aicaVar2.k = dbxrVar11;
                        aicaVar2.a = evqsVar2;
                        aicaVar2.b = fdciVar;
                        aicaVar2.c = dbwfVar2;
                        aicaVar2.d = closeable3;
                        aicaVar2.e = z2;
                        aicaVar2.f = zBooleanValue22;
                        aicaVar2.j = 6;
                        objA = this.o.a(uuidC22, new aibn(this), aicaVar2);
                        if (objA != fcylVar) {
                        }
                        if (objA != fcylVar) {
                        }
                        return fcylVar;
                    case 6:
                        boolean z11 = aicaVar2.f;
                        z2 = aicaVar2.e;
                        closeable3 = (Closeable) aicaVar2.d;
                        dbwfVar2 = (dbwf) aicaVar2.c;
                        fdciVar4 = (fdci) aicaVar2.b;
                        evqsVar4 = (evqs) aicaVar2.a;
                        dbxrVar5 = aicaVar2.k;
                        fctl.b(objC);
                        z = false;
                        z5 = z11;
                        if (z5) {
                        }
                        break;
                    case 7:
                        int i8 = aicaVar2.g;
                        z2 = aicaVar2.e;
                        enoqVar3 = (enoq) aicaVar2.d;
                        Closeable closeable9 = (Closeable) aicaVar2.c;
                        dbwfVar5 = (dbwf) aicaVar2.b;
                        fdciVar5 = (fdci) aicaVar2.a;
                        dbxr dbxrVar16 = aicaVar2.k;
                        fctl.b(objC);
                        z = false;
                        i2 = i8;
                        closeable6 = closeable9;
                        dbxrVar7 = dbxrVar16;
                        uuidC = (UUID) objC;
                        i = i2;
                        closeable5 = closeable6;
                        dbxrVar6 = dbxrVar7;
                        if (z2) {
                        }
                        break;
                    case 8:
                        int i9 = aicaVar2.g;
                        uuid2 = aicaVar2.l;
                        enoqVar3 = (enoq) aicaVar2.d;
                        Closeable closeable10 = (Closeable) aicaVar2.c;
                        dbwfVar5 = (dbwf) aicaVar2.b;
                        fdciVar5 = (fdci) aicaVar2.a;
                        dbxr dbxrVar17 = aicaVar2.k;
                        fctl.b(objC);
                        z = false;
                        i4 = i9;
                        closeable8 = closeable10;
                        dbxrVar9 = dbxrVar17;
                        ahweVar = this.c;
                        aicaVar2.k = dbxrVar9;
                        aicaVar2.a = fdciVar5;
                        aicaVar2.b = dbwfVar5;
                        aicaVar2.c = closeable8;
                        aicaVar2.d = enoqVar3;
                        aicaVar2.l = uuid2;
                        aicaVar2.g = i4;
                        aicaVar2.j = 9;
                        if (ahweVar.b(uuid2, aiaf.COMPLETE_SUCCESS, aicaVar2) != fcylVar) {
                        }
                        return fcylVar;
                    case 9:
                        int i10 = aicaVar2.g;
                        UUID uuid3 = aicaVar2.l;
                        enoq enoqVar5 = (enoq) aicaVar2.d;
                        Closeable closeable11 = (Closeable) aicaVar2.c;
                        dbwfVar5 = (dbwf) aicaVar2.b;
                        fdciVar5 = (fdci) aicaVar2.a;
                        dbxr dbxrVar18 = aicaVar2.k;
                        fctl.b(objC);
                        uuid = uuid3;
                        enoqVar4 = enoqVar5;
                        z = false;
                        i5 = i10;
                        r5 = closeable11;
                        dbxrVar10 = dbxrVar18;
                        dbxs dbxsVar22 = (dbxs) dbxt.a.createBuilder();
                        dbxsVar22.copyOnWrite();
                        dbxt dbxtVar22 = (dbxt) dbxsVar22.instance;
                        dbxtVar22.b |= 1;
                        if (1 == i5) {
                        }
                        dbxtVar22.c = z9;
                        evsn evsnVarBuild22 = dbxsVar22.build();
                        evsnVarBuild22.getClass();
                        if ((dbwfVar5.c != 3 ? (dbxg) dbwfVar5.d : dbxg.a).c == 1) {
                            break;
                        }
                        aibm aibmVar2 = new aibm(z9, ((dbwfVar5.c != 3 ? (dbxg) dbwfVar5.d : dbxg.a).c == 1 || dbxrVar10.d) ? true : z, enoqVar4, uuid, new aibj((dbxt) evsnVarBuild22), (dbxl) fdciVar5.a);
                        fczl.a(r5, null);
                        return aibmVar2;
                    case 10:
                        evqsVar = (evqs) aicaVar2.b;
                        exc = (Exception) aicaVar2.a;
                        dbxr dbxrVar19 = aicaVar2.k;
                        fctl.b(objC);
                        dbxlVar = null;
                        dbxrVar3 = dbxrVar19;
                        UUID uuidC3 = (UUID) objC;
                        enoq enoqVar6 = exc instanceof IllegalArgumentException ? enoq.INVALID_REQUEST_ARGUMENT : enoq.UNEXPECTED_EXCEPTION;
                        aibj aibjVar3 = new aibj(dbxt.a);
                        if (!dbxrVar3.d) {
                            uuidC3 = cobs.c(evqsVar);
                        }
                        UUID uuid4 = uuidC3;
                        dbwf dbwfVar12 = dbxrVar3.c;
                        if (dbwfVar12 == null) {
                            dbwfVar12 = dbwf.a;
                        }
                        if ((dbwfVar12.c == 3 ? (dbxg) dbwfVar12.d : dbxg.a).c == 1) {
                            dbwf dbwfVar13 = dbxrVar3.c;
                            if (dbwfVar13 == null) {
                                dbwfVar13 = dbwf.a;
                            }
                            dbxg dbxgVar2 = dbwfVar13.c == 3 ? (dbxg) dbwfVar13.d : dbxg.a;
                            dbxl dbxlVarB2 = dbxl.b((dbxgVar2.c == 1 ? (dbxj) dbxgVar2.d : dbxj.a).f);
                            if (dbxlVarB2 == null) {
                                dbxlVarB2 = dbxl.UNRECOGNIZED;
                            }
                            dbxlVar2 = dbxlVarB2;
                        } else {
                            dbxlVar2 = dbxlVar;
                        }
                        return new aibm(enoqVar6, uuid4, aibjVar3, dbxlVar2, 2);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th6) {
                th = th6;
                parcelFileDescriptor = r5;
            }
        } catch (Throwable th7) {
            th = th7;
            closeable = r5;
            r15 = dbxrVar10;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ParcelFileDescriptor parcelFileDescriptor, dbwf dbwfVar, UUID uuid, fcxy fcxyVar) throws Throwable {
        aicd aicdVar;
        if (fcxyVar instanceof aicd) {
            aicdVar = (aicd) fcxyVar;
            int i = aicdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aicdVar.c = i - Integer.MIN_VALUE;
            } else {
                aicdVar = new aicd(this, fcxyVar);
            }
        }
        Object obj = aicdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aicdVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                ahzu ahzuVar = this.j;
                ahzuVar.g("Copying database to restore directory");
                File fileA = this.l.a(parcelFileDescriptor);
                dbxg dbxgVar = dbwfVar.c == 3 ? (dbxg) dbwfVar.d : dbxg.a;
                int i3 = (int) (dbxgVar.c == 1 ? (dbxj) dbxgVar.d : dbxj.a).h;
                int i4 = dbwfVar.c;
                dbxg dbxgVar2 = i4 == 3 ? (dbxg) dbwfVar.d : dbxg.a;
                String str = (dbxgVar2.c == 1 ? (dbxj) dbxgVar2.d : dbxj.a).d;
                str.getClass();
                dbxg dbxgVar3 = i4 == 3 ? (dbxg) dbwfVar.d : dbxg.a;
                evvp evvpVar = (dbxgVar3.c == 1 ? (dbxj) dbxgVar3.d : dbxj.a).e;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                evvpVar.getClass();
                Instant instantD = evxd.d(evvpVar);
                int i5 = dbwfVar.c;
                dbxg dbxgVar4 = i5 == 3 ? (dbxg) dbwfVar.d : dbxg.a;
                int i6 = (int) (dbxgVar4.c == 1 ? (dbxj) dbxgVar4.d : dbxj.a).c;
                dbxg dbxgVar5 = i5 == 3 ? (dbxg) dbwfVar.d : dbxg.a;
                szu szuVar = new szu(i3, str, instantD, i6, (int) (dbxgVar5.c == 1 ? (dbxj) dbxgVar5.d : dbxj.a).g);
                ahzuVar.g("Copying database to restore directory succeeded, requesting Bugle DB restore");
                ahwe ahweVar = this.c;
                aicdVar.c = 1;
                if (ahweVar.h(uuid, fileA, szuVar, aicdVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
            return true;
        } catch (ahwf unused) {
            this.j.k("Copying database to restore directory failed");
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dbwk
    public final void h(dbxa dbxaVar, fcsf fcsfVar) {
        Duration durationOfMillis = Duration.ofMillis(this.e.a());
        this.j.e("Starting handshake on target device, request=%s", fczx.c(fczx.a, dbxaVar.toByteArray()));
        auvw.k(this.m, null, null, new aibs(this, fcsfVar, durationOfMillis, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dbwk
    public final void i(dbxr dbxrVar, fcsf fcsfVar) {
        auvw.k(this.m, null, null, new aibz(this, dbxrVar, fbog.k(), fcsfVar, Duration.ofMillis(this.e.a()), null), 3);
    }
}
