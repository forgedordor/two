package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amok implements anpj {
    private static final ekrg e = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/EmergencyRcsAvailabilitySupplier");
    public final fdjx a;
    public final anpj b;
    public cquc c;
    public final cqtq d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amok(fdjx fdjxVar, cqtp cqtpVar, anpj anpjVar) {
        this.a = fdjxVar;
        this.b = anpjVar;
        this.d = cqtpVar.a(new amog(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final cquc a(final anpi anpiVar) {
        return this.d.a(new cqtk() { // from class: amod
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                return anpiVar.a();
            }
        }, "EmergencyRcsAvailabilitySupplier::Register", "EmergencyRcsAvailabilitySupplier::Callback", "EmergencyRcsAvailabilitySupplier:Unregister");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final eiju b() {
        return auvw.c(this.a, fcyi.a, fdjz.a, new amoe(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final /* bridge */ /* synthetic */ Object c() {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) {
        amoh amohVar;
        if (fcxyVar instanceof amoh) {
            amohVar = (amoh) fcxyVar;
            int i = amohVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                amohVar.c = i - Integer.MIN_VALUE;
            } else {
                amohVar = new amoh(this, fcxyVar);
            }
        }
        Object objC = amohVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = amohVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.b.b();
            eijuVarB.getClass();
            amohVar.c = 1;
            objC = fdxs.c(eijuVarB, amohVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        ResolvedRecipient resolvedRecipient = (ResolvedRecipient) fcva.Y((List) objC);
        if (resolvedRecipient != null) {
            return Boolean.valueOf(resolvedRecipient.g().b().isPresent());
        }
        ((ekrd) e.j().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/EmergencyRcsAvailabilitySupplier", "hasMatchingEmergencyConfig", 66, "EmergencyRcsAvailabilitySupplier.kt")).q("No recipient or too many recipients found for emergency rcs");
        return false;
    }
}
