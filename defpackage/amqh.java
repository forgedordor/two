package defpackage;

import android.location.Location;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.util.Optional;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amqh implements anpj {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/location/EmergencyLocationSupplier");
    public final eosc b;
    public final fdjx c;
    public final ddnn d;
    public final anpj e;
    public final evrj f;
    public final evrj g;
    public final long h;
    public final eigp i;
    public final AtomicReference j = new AtomicReference(null);
    public final AtomicBoolean k = new AtomicBoolean(false);
    public final ddnu l = new ddnu() { // from class: ampx
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        @Override // defpackage.ddnu
        public final void h(Location location) throws IOException {
            location.getClass();
            amqh amqhVar = this.a;
            eieh eiehVarA = amqhVar.i.a("EmergencyLocationSupplier#onLocationChanged");
            try {
                auvw.m(amqhVar.c, null, new amqd(location, amqhVar, null), 3);
                fczl.a(eiehVarA, null);
            } finally {
            }
        }
    };
    public cquc m;
    public final cqtq n;
    private final boolean o;
    private final anpj p;
    private final anpj q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amqh(eosc eoscVar, fdjx fdjxVar, cqtp cqtpVar, ddnn ddnnVar, anpj anpjVar, evrj evrjVar, evrj evrjVar2, long j, boolean z, eigp eigpVar, anpj anpjVar2, anpj anpjVar3) {
        this.b = eoscVar;
        this.c = fdjxVar;
        this.d = ddnnVar;
        this.e = anpjVar;
        this.f = evrjVar;
        this.g = evrjVar2;
        this.h = j;
        this.o = z;
        this.i = eigpVar;
        this.p = anpjVar2;
        this.q = anpjVar3;
        this.n = cqtpVar.a(new amqa(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final cquc a(final anpi anpiVar) {
        return this.n.a(new cqtk() { // from class: ampw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                return anpiVar.a();
            }
        }, "EmergencyLocationSupplier:register", "EmergencyLocationSupplier:callback", "EmergencyLocationSupplier:unregister");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final eiju b() {
        return auvw.c(this.c, fcyi.a, fdjz.a, new ampy(this, null));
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
    public final Object d(fcxy fcxyVar) throws Throwable {
        amqb amqbVar;
        if (fcxyVar instanceof amqb) {
            amqbVar = (amqb) fcxyVar;
            int i = amqbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                amqbVar.c = i - Integer.MIN_VALUE;
            } else {
                amqbVar = new amqb(this, fcxyVar);
            }
        }
        Object objC = amqbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = amqbVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.q.b();
            eijuVarB.getClass();
            amqbVar.c = 1;
            objC = fdxs.c(eijuVarB, amqbVar);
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
        if (resolvedRecipient == null) {
            ((ekrd) a.j().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/location/EmergencyLocationSupplier", "isMockedLocationAllowed", 174, "EmergencyLocationSupplier.kt")).q("No recipient or too many recipients found for emergency rcs");
            return false;
        }
        Optional optionalB = resolvedRecipient.g().b();
        if (optionalB.isEmpty()) {
            ((ekrd) a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/location/EmergencyLocationSupplier", "isMockedLocationAllowed", 179, "EmergencyLocationSupplier.kt")).q("ERCSConfig not available for conversation");
            return false;
        }
        if (!((famt) optionalB.get()).e && !this.o) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        amqg amqgVar;
        if (fcxyVar instanceof amqg) {
            amqgVar = (amqg) fcxyVar;
            int i = amqgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                amqgVar.c = i - Integer.MIN_VALUE;
            } else {
                amqgVar = new amqg(this, fcxyVar);
            }
        }
        Object objC = amqgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = amqgVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.p.b();
            eijuVarB.getClass();
            amqgVar.c = 1;
            objC = fdxs.c(eijuVarB, amqgVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return Boolean.valueOf(((Map) objC).isEmpty());
    }
}
