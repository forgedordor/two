package defpackage;

import android.location.Location;
import j$.time.Duration;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class amqd extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ Location c;
    final /* synthetic */ amqh d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public amqd(Location location, amqh amqhVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = location;
        this.d = amqhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((amqd) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0087, code lost:
    
        if (r11 != r0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0141, code lost:
    
        if (r11 != r0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b0  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Location location;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            ampm ampmVar = (ampm) ampn.a.createBuilder();
            evvo evvoVar = (evvo) evvp.a.createBuilder();
            Location location2 = this.c;
            long seconds = Duration.ofMillis(location2.getTime()).toSeconds();
            evvoVar.copyOnWrite();
            ((evvp) evvoVar.instance).b = seconds;
            ampmVar.copyOnWrite();
            ampn ampnVar = (ampn) ampmVar.instance;
            evvp evvpVar = (evvp) evvoVar.build();
            evvpVar.getClass();
            ampnVar.h = evvpVar;
            ampnVar.b |= 4;
            double latitude = location2.getLatitude();
            ampmVar.copyOnWrite();
            ((ampn) ampmVar.instance).c = latitude;
            double longitude = location2.getLongitude();
            ampmVar.copyOnWrite();
            ((ampn) ampmVar.instance).d = longitude;
            obj2 = ampmVar;
            if (kzy.a(location2)) {
                amqh amqhVar = this.d;
                this.a = ampmVar;
                this.b = 1;
                obj = amqhVar.d(this);
                obj3 = ampmVar;
            } else {
                location = this.c;
                if (location.hasAccuracy()) {
                    if (location.getAccuracy() > this.d.h) {
                        ((ekrd) amqh.a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/location/EmergencyLocationSupplier$onLocationChanged$1$1", "invokeSuspend", 136, "EmergencyLocationSupplier.kt")).t("Location has lower accuracy than needed", new Float(location.getAccuracy()));
                        return fctx.a;
                    }
                    float accuracy = location.getAccuracy();
                    ((evsf) obj2).copyOnWrite();
                    ampn ampnVar2 = (ampn) ((ampm) obj2).instance;
                    ampn ampnVar3 = ampn.a;
                    ampnVar2.e = accuracy;
                }
                if (location.hasAltitude() && location.hasVerticalAccuracy()) {
                    double altitude = location.getAltitude();
                    ampm ampmVar2 = (evsf) obj2;
                    ampmVar2.copyOnWrite();
                    ampm ampmVar3 = (ampm) obj2;
                    ampn ampnVar4 = (ampn) ampmVar3.instance;
                    ampn ampnVar5 = ampn.a;
                    ampnVar4.b = 1 | ampnVar4.b;
                    ampnVar4.f = altitude;
                    float verticalAccuracyMeters = location.getVerticalAccuracyMeters();
                    ampmVar2.copyOnWrite();
                    ampn ampnVar6 = (ampn) ampmVar3.instance;
                    ampnVar6.b |= 2;
                    ampnVar6.g = verticalAccuracyMeters;
                }
                amqh amqhVar2 = this.d;
                amqhVar2.j.set(((evsf) obj2).build());
                this.a = null;
                this.b = 2;
                obj = amqhVar2.e(this);
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            if (((Boolean) obj).booleanValue()) {
                this.d.n.c(new Supplier() { // from class: amqc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return null;
                    }
                }, "EmergencyLocationSupplier:Notify");
            }
            return fctx.a;
        }
        Object obj4 = this.a;
        fctl.b(obj);
        obj3 = obj4;
        obj2 = obj3;
        if (!((Boolean) obj).booleanValue()) {
            ((ekrd) amqh.a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/location/EmergencyLocationSupplier$onLocationChanged$1$1", "invokeSuspend", 131, "EmergencyLocationSupplier.kt")).q("Mocked location is not allowed for Emergency RCS");
            return fctx.a;
        }
        location = this.c;
        if (location.hasAccuracy()) {
        }
        if (location.hasAltitude()) {
            double altitude2 = location.getAltitude();
            ampm ampmVar22 = (evsf) obj2;
            ampmVar22.copyOnWrite();
            ampm ampmVar32 = (ampm) obj2;
            ampn ampnVar42 = (ampn) ampmVar32.instance;
            ampn ampnVar52 = ampn.a;
            ampnVar42.b = 1 | ampnVar42.b;
            ampnVar42.f = altitude2;
            float verticalAccuracyMeters2 = location.getVerticalAccuracyMeters();
            ampmVar22.copyOnWrite();
            ampn ampnVar62 = (ampn) ampmVar32.instance;
            ampnVar62.b |= 2;
            ampnVar62.g = verticalAccuracyMeters2;
        }
        amqh amqhVar22 = this.d;
        amqhVar22.j.set(((evsf) obj2).build());
        this.a = null;
        this.b = 2;
        obj = amqhVar22.e(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new amqd(this.c, this.d, fcxyVar);
    }
}
