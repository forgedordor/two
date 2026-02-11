package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.util.Optional;
import java.net.URL;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ampk implements anpj {
    private static final ekrg g = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/geofilter/GeofilterDbSupplier");
    public final fdjx a;
    public final anpj b;
    public cquc d;
    public final cqtq f;
    private final akfb h;
    public final feav c = new feaz();
    public final AtomicReference e = new AtomicReference(null);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ampk(fdjx fdjxVar, cqtp cqtpVar, akfb akfbVar, anpj anpjVar) {
        this.a = fdjxVar;
        this.h = akfbVar;
        this.b = anpjVar;
        this.f = cqtpVar.a(new amph(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final cquc a(final anpi anpiVar) {
        return this.f.a(new cqtk() { // from class: ampc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                return anpiVar.a();
            }
        }, "GeofilterDbSupplier::Register", "GeofilterDbSupplier::Callback", "GeofilterDbSupplier::Unregister");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final eiju b() {
        return auvw.c(this.a, fcyi.a, fdjz.a, new ampe(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final /* bridge */ /* synthetic */ Object c() {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r10 != r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        ampd ampdVar;
        if (fcxyVar instanceof ampd) {
            ampdVar = (ampd) fcxyVar;
            int i = ampdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ampdVar.c = i - Integer.MIN_VALUE;
            } else {
                ampdVar = new ampd(this, fcxyVar);
            }
        }
        Object objE = ampdVar.a;
        Object obj = fcyl.a;
        int i2 = ampdVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            ampdVar.c = 1;
            objE = e(ampdVar);
            if (objE != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
            eupd eupdVar = (eupd) objE;
            if (eupdVar == null) {
                ((ekrd) g.j().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/geofilter/GeofilterDbSupplier", "fetchAndSaveGeofilterDb", 87, "GeofilterDbSupplier.kt")).q("Failed to fetch geofilterdb");
                return null;
            }
            this.e.set(eupdVar);
            return eupdVar;
        }
        fctl.b(objE);
        famt famtVar = (famt) objE;
        if (famtVar == null) {
            ((ekrd) g.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/geofilter/GeofilterDbSupplier", "fetchAndSaveGeofilterDb", 82, "GeofilterDbSupplier.kt")).q("ERCSConfig not available");
            return null;
        }
        akfb akfbVar = this.h;
        URL url = new URL(famtVar.d);
        ampdVar.c = 2;
        objE = fdin.a(eicg.a(akfbVar.b), new akfa(null, url, akfbVar), ampdVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        ampf ampfVar;
        if (fcxyVar instanceof ampf) {
            ampfVar = (ampf) fcxyVar;
            int i = ampfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ampfVar.c = i - Integer.MIN_VALUE;
            } else {
                ampfVar = new ampf(this, fcxyVar);
            }
        }
        Object objC = ampfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ampfVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.b.b();
            eijuVarB.getClass();
            ampfVar.c = 1;
            objC = fdxs.c(eijuVarB, ampfVar);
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
            ((ekrd) g.j().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/geofilter/GeofilterDbSupplier", "getERCSConfigOrNull", 98, "GeofilterDbSupplier.kt")).q("No recipient or too many recipients found for emergency rcs");
            return null;
        }
        Optional optionalB = resolvedRecipient.g().b();
        if (!optionalB.isEmpty()) {
            return optionalB.get();
        }
        ((ekrd) g.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/geofilter/GeofilterDbSupplier", "getERCSConfigOrNull", 103, "GeofilterDbSupplier.kt")).q("ERCSConfig not available for conversation");
        return null;
    }
}
