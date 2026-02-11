package defpackage;

import io.grpc.Status;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fckx extends fbrt {
    private final boolean a;
    private final int b = 5;
    private final int c = 5;
    private final fbzu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fckx(boolean z, int i, int i2, fbzu fbzuVar) {
        this.a = z;
        fbzuVar.getClass();
        this.d = fbzuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b0 A[Catch: RuntimeException -> 0x00aa, TryCatch #0 {RuntimeException -> 0x00aa, blocks: (B:6:0x000a, B:8:0x0017, B:9:0x001e, B:11:0x0024, B:13:0x002c, B:14:0x003b, B:17:0x0042, B:18:0x004b, B:20:0x0051, B:22:0x005d, B:23:0x007e, B:24:0x00a4, B:25:0x00a5, B:30:0x00b0, B:32:0x00b6, B:33:0x00c1, B:35:0x00c7, B:37:0x00d6, B:38:0x00da, B:40:0x00e0, B:41:0x00f5, B:43:0x00ff, B:44:0x010c), top: B:109:0x000a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0133  */
    @Override // defpackage.fbrt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fbro a(Map map) {
        fbro fbroVar;
        List<Map> listUnmodifiableList;
        List<fcme> listUnmodifiableList2;
        String strE;
        fbro fbroVarB;
        Object obj;
        fcko fckoVar;
        fchk fchkVar;
        Map mapI;
        try {
            fbzu fbzuVar = this.d;
            boolean z = true;
            fchi fchiVar = null;
            if (map != null) {
                try {
                    ArrayList arrayList = new ArrayList();
                    if (map.containsKey("loadBalancingConfig")) {
                        arrayList.addAll(fcff.g(map, "loadBalancingConfig"));
                    }
                    if (arrayList.isEmpty() && (strE = fcff.e(map, "loadBalancingPolicy")) != null) {
                        arrayList.add(Collections.singletonMap(strE.toLowerCase(Locale.ROOT), Collections.EMPTY_MAP));
                    }
                    listUnmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                } catch (RuntimeException e) {
                    fbroVar = new fbro(Status.d.withDescription("can't parse load balancer configuration").d(e));
                }
                if (listUnmodifiableList == null) {
                    listUnmodifiableList2 = null;
                    if (listUnmodifiableList2 == null || listUnmodifiableList2.isEmpty()) {
                        fbroVarB = null;
                    } else {
                        fbql fbqlVar = fbzuVar.a;
                        ArrayList arrayList2 = new ArrayList();
                        for (fcme fcmeVar : listUnmodifiableList2) {
                            String str = fcmeVar.a;
                            fbqj fbqjVarA = fbqlVar.a(str);
                            if (fbqjVarA == null) {
                                arrayList2.add(str);
                            } else {
                                if (!arrayList2.isEmpty()) {
                                    Logger.getLogger(fcmg.class.getName()).logp(Level.FINEST, "io.grpc.internal.ServiceConfigUtil", "selectLbPolicyFromList", "{0} specified by Service Config are not available", arrayList2);
                                }
                                fbroVarB = fbqjVarA.b(fcmeVar.b);
                                if (fbroVarB.a == null) {
                                    fbroVarB = new fbro(new fcmf(fbqjVarA, fbroVarB.b));
                                }
                            }
                        }
                        fbroVar = new fbro(Status.d.withDescription(a.b(arrayList2, "None of ", " specified by Service Config are available.")));
                        fbroVarB = fbroVar;
                    }
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    for (Map map2 : listUnmodifiableList) {
                        if (map2.size() != 1) {
                            throw new RuntimeException("There are " + map2.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + String.valueOf(map2));
                        }
                        String str2 = (String) ((Map.Entry) map2.entrySet().iterator().next()).getKey();
                        arrayList3.add(new fcme(str2, fcff.i(map2, str2)));
                    }
                    listUnmodifiableList2 = DesugarCollections.unmodifiableList(arrayList3);
                    if (listUnmodifiableList2 == null) {
                        fbroVarB = null;
                    }
                }
            } else {
                listUnmodifiableList2 = null;
                if (listUnmodifiableList2 == null) {
                }
            }
            if (fbroVarB == null) {
                obj = null;
            } else {
                Status status = fbroVarB.a;
                if (status != null) {
                    return new fbro(status);
                }
                obj = fbroVarB.b;
            }
            boolean z2 = this.a;
            if (!z2 || map == null || (mapI = fcff.i(map, "retryThrottling")) == null) {
                fckoVar = null;
            } else {
                float fFloatValue = fcff.b(mapI, "maxTokens").floatValue();
                float fFloatValue2 = fcff.b(mapI, "tokenRatio").floatValue();
                ejwl.m(fFloatValue > 0.0f, "maxToken should be greater than zero");
                ejwl.m(fFloatValue2 > 0.0f, "tokenRatio should be greater than zero");
                fckoVar = new fcko(fFloatValue, fFloatValue2);
            }
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            Map mapI2 = map == null ? null : fcff.i(map, "healthCheckConfig");
            List<Map> listG = fcff.g(map, "methodConfig");
            if (listG == null) {
                fchkVar = new fchk(null, map3, map4, fckoVar, obj, mapI2);
            } else {
                for (Map map5 : listG) {
                    fchi fchiVar2 = new fchi(map5, z2, 5, 5);
                    List<Map> listG2 = fcff.g(map5, "name");
                    if (listG2 == null || listG2.isEmpty()) {
                        z = z;
                    } else {
                        for (Map map6 : listG2) {
                            String strE2 = fcff.e(map6, "service");
                            boolean z3 = z;
                            String strE3 = fcff.e(map6, "method");
                            if (ejwk.c(strE2)) {
                                ejwl.f(ejwk.c(strE3), "missing service name for method %s", strE3);
                                ejwl.f(fchiVar == null ? z3 : false, "Duplicate default method config in service config %s", map);
                                fchiVar = fchiVar2;
                            } else if (ejwk.c(strE3)) {
                                ejwl.f(!map4.containsKey(strE2), "Duplicate service %s", strE2);
                                map4.put(strE2, fchiVar2);
                            } else {
                                String strC = fbrk.c(strE2, strE3);
                                ejwl.f(!map3.containsKey(strC), "Duplicate method name %s", strC);
                                map3.put(strC, fchiVar2);
                            }
                            z = z3;
                        }
                    }
                }
                fchkVar = new fchk(fchiVar, map3, map4, fckoVar, obj, mapI2);
            }
            return new fbro(fchkVar);
        } catch (RuntimeException e2) {
            return new fbro(Status.d.withDescription("failed to parse service config").d(e2));
        }
    }
}
