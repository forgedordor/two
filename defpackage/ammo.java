package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ammo extends fcyz implements fdat {
    Object a;
    Object b;
    boolean c;
    int d;
    final /* synthetic */ ammt e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ammo(ammt ammtVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = ammtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ammo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v20, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v28, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ff, code lost:
    
        if (r12 == r0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x014c, code lost:
    
        if (r12 != r0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01db, code lost:
    
        if (r12 != r0) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b6  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        amlm amlmVar;
        Object obj2;
        ammt ammtVar;
        Map map;
        Map map2;
        Map map3;
        boolean zF;
        fcyl fcylVar = fcyl.a;
        switch (this.d) {
            case 0:
                fctl.b(obj);
                eiju eijuVarB = this.e.c.b();
                eijuVarB.getClass();
                this.d = 1;
                obj = fdxs.c(eijuVarB, this);
                if (obj != fcylVar) {
                    obj.getClass();
                    amlmVar = (amlm) obj;
                    if (!amlmVar.e().g) {
                        eiju eijuVarB2 = this.e.e.b();
                        eijuVarB2.getClass();
                        this.a = amlmVar;
                        this.d = 2;
                        Object objC = fdxs.c(eijuVarB2, this);
                        if (objC != fcylVar) {
                            obj2 = amlmVar;
                            obj = objC;
                            ammtVar = this.e;
                            map = (Map) obj;
                            if (!ammtVar.f((amqj) map.get(amrb.a))) {
                                ((ekrd) ammt.a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/emergency/EmergencyComposeConstraintsSupplier$getAsync$1", "invokeSuspend", 57, "EmergencyComposeConstraintsSupplier.kt")).q("Emergency RCS is available due to active RCS emergency session.");
                                return obj2;
                            }
                            eiju eijuVarB3 = ammtVar.g.b();
                            this.a = obj2;
                            this.b = map;
                            this.d = 3;
                            Object objC2 = fdxs.c(eijuVarB3, this);
                            if (objC2 != fcylVar) {
                                map2 = map;
                                obj = objC2;
                                if (!((Boolean) obj).booleanValue()) {
                                    eiju eijuVarB4 = this.e.f.b();
                                    this.a = obj2;
                                    this.b = map2;
                                    this.d = 5;
                                    obj = fdxs.c(eijuVarB4, this);
                                    map3 = map2;
                                    if (obj != fcylVar) {
                                        if (!((Boolean) obj).booleanValue()) {
                                            ammt ammtVar2 = this.e;
                                            zF = ammtVar2.f((amqj) map3.get(amrb.b));
                                            eiju eijuVarB5 = ammtVar2.d.b();
                                            this.a = obj2;
                                            this.b = null;
                                            this.c = zF;
                                            this.d = 7;
                                            obj = fdxs.c(eijuVarB5, this);
                                            if (obj != fcylVar) {
                                                Boolean bool = (Boolean) obj;
                                                ekrg ekrgVar = ammt.a;
                                                ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/emergency/EmergencyComposeConstraintsSupplier$getAsync$1", "invokeSuspend", 83, "EmergencyComposeConstraintsSupplier.kt")).t("Geofilter constraint passed: %b", bool);
                                                if (!zF) {
                                                    ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/emergency/EmergencyComposeConstraintsSupplier$getAsync$1", "invokeSuspend", 91, "EmergencyComposeConstraintsSupplier.kt")).q("Emergency RCS is not available due to active XMS emergency session.");
                                                } else {
                                                    if (bool.booleanValue()) {
                                                        ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/emergency/EmergencyComposeConstraintsSupplier$getAsync$1", "invokeSuspend", 86, "EmergencyComposeConstraintsSupplier.kt")).q("Emergency RCS is available due to local geofilter check passing.");
                                                        return obj2;
                                                    }
                                                    ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/emergency/EmergencyComposeConstraintsSupplier$getAsync$1", "invokeSuspend", 93, "EmergencyComposeConstraintsSupplier.kt")).q("Emergency RCS is not available due to failed geofilter constraint");
                                                }
                                                eiju eijuVarD = this.e.e().d();
                                                this.a = null;
                                                this.d = 8;
                                                obj = fdxs.c(eijuVarD, this);
                                                break;
                                            }
                                        } else {
                                            ((ekrd) ammt.a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/emergency/EmergencyComposeConstraintsSupplier$getAsync$1", "invokeSuspend", 73, "EmergencyComposeConstraintsSupplier.kt")).q("Emergency RCS is not available because user is on a carrier that does not support emergency RCS.");
                                            eiju eijuVarD2 = this.e.e().d();
                                            this.a = null;
                                            this.b = null;
                                            this.d = 6;
                                            obj = fdxs.c(eijuVarD2, this);
                                            break;
                                        }
                                    }
                                } else {
                                    ((ekrd) ammt.a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/emergency/EmergencyComposeConstraintsSupplier$getAsync$1", "invokeSuspend", 63, "EmergencyComposeConstraintsSupplier.kt")).q("Emergency RCS is not available because user is using Voice Access.");
                                    eiju eijuVarD3 = this.e.e().d();
                                    this.a = null;
                                    this.b = null;
                                    this.d = 4;
                                    obj = fdxs.c(eijuVarD3, this);
                                    break;
                                }
                            }
                        }
                    } else {
                        ((ekrd) ammt.a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/emergency/EmergencyComposeConstraintsSupplier$getAsync$1", "invokeSuspend", 51, "EmergencyComposeConstraintsSupplier.kt")).q("Emergency RCS is not available because baseline transport feature set is not rich.");
                        return amlmVar;
                    }
                }
                return fcylVar;
            case 1:
                fctl.b(obj);
                obj.getClass();
                amlmVar = (amlm) obj;
                if (!amlmVar.e().g) {
                }
                break;
            case 2:
                Object obj3 = this.a;
                fctl.b(obj);
                obj2 = obj3;
                ammtVar = this.e;
                map = (Map) obj;
                if (!ammtVar.f((amqj) map.get(amrb.a))) {
                }
                break;
            case 3:
                Object obj4 = this.b;
                obj2 = this.a;
                fctl.b(obj);
                map2 = obj4;
                if (!((Boolean) obj).booleanValue()) {
                }
                return fcylVar;
            case 4:
                fctl.b(obj);
                obj.getClass();
                return obj;
            case 5:
                Object obj5 = this.b;
                obj2 = this.a;
                fctl.b(obj);
                map3 = obj5;
                if (!((Boolean) obj).booleanValue()) {
                }
                return fcylVar;
            case 6:
                fctl.b(obj);
                obj.getClass();
                return obj;
            case 7:
                zF = this.c;
                obj2 = this.a;
                fctl.b(obj);
                Boolean bool2 = (Boolean) obj;
                ekrg ekrgVar2 = ammt.a;
                ((ekrd) ekrgVar2.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/constraints/emergency/EmergencyComposeConstraintsSupplier$getAsync$1", "invokeSuspend", 83, "EmergencyComposeConstraintsSupplier.kt")).t("Geofilter constraint passed: %b", bool2);
                if (!zF) {
                }
                eiju eijuVarD4 = this.e.e().d();
                this.a = null;
                this.d = 8;
                obj = fdxs.c(eijuVarD4, this);
                break;
            default:
                fctl.b(obj);
                obj.getClass();
                return obj;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ammo(this.e, fcxyVar);
    }
}
