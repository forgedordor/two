package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.time.Duration;
import j$.time.Instant;
import java.io.Closeable;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cskr extends fcyz implements fdat {
    int a;
    final /* synthetic */ csks b;
    final /* synthetic */ MessageIdType c;
    final /* synthetic */ csdl d;
    final /* synthetic */ int e;
    Object f;
    Object g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cskr(fcxy fcxyVar, csks csksVar, MessageIdType messageIdType, csdl csdlVar, int i) {
        super(2, fcxyVar);
        this.b = csksVar;
        this.c = messageIdType;
        this.d = csdlVar;
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cskr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:86:0x0009 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e0  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v29, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Throwable th;
        csch cschVar;
        cscu cscuVar;
        Closeable closeable;
        Object objA;
        Object next;
        Object objE;
        csch cschVar2;
        cseu cseuVar;
        csev csevVar;
        csch cschVar3;
        csdd csddVar;
        csdb csdbVar;
        fcyl fcylVar = fcyl.a;
        ?? r2 = this.a;
        ?? r3 = 2;
        try {
            if (r2 == 0) {
                fctl.b(obj);
                csks csksVar = this.b;
                baxe baxeVar = (baxe) csksVar.e.b();
                MessageIdType messageIdType = this.c;
                MessageCoreData messageCoreDataW = baxeVar.w(messageIdType);
                if (messageCoreDataW == null) {
                    ekrw ekrwVarF = csks.a.f();
                    ekrwVarF.X(eksq.a, "BugleSpam");
                    ekrd ekrdVar = (ekrd) ekrwVarF;
                    ekrdVar.X(cqnc.b, messageIdType);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/spam/reclassification/SpamReclassification$reclassifySpam$lambda$4$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 132, "SpamReclassification.kt")).q("reclassification skipped: The message has been deleted since we last checked its spam status.");
                    return fctx.a;
                }
                long hours = Duration.between(Instant.ofEpochMilli(messageCoreDataW.o()), ((cogw) csksVar.k.b()).f()).toHours();
                cczi ccziVar = csks.b;
                if (hours >= ((Number) ccziVar.e()).intValue()) {
                    ekrw ekrwVarJ = csks.a.j();
                    ekrwVarJ.X(eksq.a, "BugleSpam");
                    ekrd ekrdVar2 = (ekrd) ekrwVarJ;
                    ekrdVar2.X(cqnc.b, messageIdType);
                    ekrd ekrdVar3 = (ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/util/spam/reclassification/SpamReclassification$reclassifySpam$lambda$4$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 147, "SpamReclassification.kt");
                    Object objE2 = ccziVar.e();
                    objE2.getClass();
                    ekrdVar3.y("reclassification skipped: hours since message received %d exceeds maximum %d", hours, ((Number) objE2).intValue());
                    return fctx.a;
                }
                List listA = csdy.a((csea) csksVar.f.b(), new cspi(messageIdType), null, 2);
                if (!listA.isEmpty()) {
                    Iterator it = listA.iterator();
                    while (it.hasNext()) {
                        if (((csnw) it.next()).a == this.d) {
                            return fctx.a;
                        }
                    }
                }
                bvdk bvdkVarS = ((bakt) csksVar.d.b()).s(messageCoreDataW.A());
                if (bvdkVarS != null && bvdkVarS.g()) {
                    ekrw ekrwVarF2 = csks.a.f();
                    ekrwVarF2.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarF2.h("com/google/android/apps/messaging/shared/util/spam/reclassification/SpamReclassification$reclassifySpam$lambda$4$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 174, "SpamReclassification.kt")).q("reclassification skipped: the conversation is already hidden, so reclassifying won't benefit the user");
                    return fctx.a;
                }
                cscs cscsVar = (cscs) csksVar.j.b();
                this.a = 1;
                objA = cscsVar.a(messageCoreDataW, null, null, this);
                if (objA != fcylVar) {
                }
                return fcylVar;
            }
            if (r2 == 1) {
                fctl.b(obj);
                objA = obj;
            } else {
                if (r2 != 2) {
                    csddVar = (csdd) this.f;
                    cschVar3 = (csch) this.h;
                    fctl.b(obj);
                    if (csddVar.d != null) {
                        this.b.b(this.d, this.c, csddVar, this.e + 1);
                    }
                    csdbVar = csddVar.e;
                    if (csdbVar != null) {
                        ((csda) this.b.i.b()).a(cschVar3, csdbVar, this.d);
                    }
                    return fctx.a;
                }
                Object obj2 = this.g;
                cscu cscuVar2 = (cscu) this.f;
                cschVar = (csch) this.h;
                fctl.b(obj);
                objE = obj;
                r2 = obj2;
                r3 = cscuVar2;
                cschVar2 = cschVar;
                try {
                    csdd csddVar2 = (csdd) objE;
                    fczl.a(r2, null);
                    cseuVar = (cseu) this.b.g.b();
                    csevVar = new csev(cschVar2, csddVar2, this.d, eoeo.RECLASSIFICATION, new Integer(this.e), false, 32);
                    this.h = cschVar2;
                    this.f = csddVar2;
                    this.g = null;
                    this.a = 3;
                    if (cseuVar.b(csevVar, this) != fcylVar) {
                        cschVar3 = cschVar2;
                        csddVar = csddVar2;
                        if (csddVar.d != null) {
                        }
                        csdbVar = csddVar.e;
                        if (csdbVar != null) {
                        }
                        return fctx.a;
                    }
                    return fcylVar;
                } catch (Throwable th2) {
                    th = th2;
                    cschVar = cschVar2;
                    closeable = r2;
                    cscuVar = r3;
                    try {
                        ((csed) this.b.h.b()).b(cschVar.r.a, th, cscuVar.a(), eoeo.RECLASSIFICATION, this.e);
                        fctx fctxVar = fctx.a;
                        fczl.a(closeable, null);
                        return fctxVar;
                    } finally {
                    }
                }
            }
            csks csksVar2 = this.b;
            csdl csdlVar = this.d;
            cschVar = (csch) objA;
            Object objB = csksVar2.c.b();
            objB.getClass();
            Iterator it2 = ((Iterable) objB).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if (((cscu) next).a() == csdlVar) {
                    break;
                }
            }
            cscu cscuVar3 = (cscu) next;
            if (cscuVar3 == null) {
                Objects.toString(csdlVar);
                throw new IllegalStateException("No protection installed with spam source type: ".concat(String.valueOf(csdlVar)));
            }
            eieu eieuVarC = cscuVar3.c();
            int i = this.e;
            this.h = cschVar;
            this.f = cscuVar3;
            this.g = eieuVarC;
            this.a = 2;
            objE = cscuVar3.e(cschVar, i, this);
            r2 = eieuVarC;
            r3 = cscuVar3;
            if (objE != fcylVar) {
                cschVar2 = cschVar;
                csdd csddVar22 = (csdd) objE;
                fczl.a(r2, null);
                cseuVar = (cseu) this.b.g.b();
                csevVar = new csev(cschVar2, csddVar22, this.d, eoeo.RECLASSIFICATION, new Integer(this.e), false, 32);
                this.h = cschVar2;
                this.f = csddVar22;
                this.g = null;
                this.a = 3;
                if (cseuVar.b(csevVar, this) != fcylVar) {
                }
            }
            return fcylVar;
        } catch (Throwable th3) {
            th = th3;
            closeable = r2;
            cscuVar = r3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cskr cskrVar = new cskr(fcxyVar, this.b, this.c, this.d, this.e);
        cskrVar.h = obj;
        return cskrVar;
    }
}
