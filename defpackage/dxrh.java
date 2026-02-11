package defpackage;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.net.SocketException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import javax.net.ssl.SSLException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxrh implements dxqr {
    public static final eksp a = eksp.c("GnpSdk");
    private static final dxju b = dxju.b("X-Goog-Api-Key");
    private static final dxju c = dxju.b("X-Android-Cert");
    private static final dxju d = dxju.b("X-Android-Package");
    private static final dxju e = dxju.b("Authorization");
    private static final dxju f = dxju.b("Cookie");
    private final dxjt g;
    private final dxgy h;
    private final String i;
    private final dxlw j;
    private final Context k;
    private final String l;
    private final fcyh m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        dxju.b("X-Goog-Visitor-Id");
        dxju.b("X-Goog-Fitbit-Oauth-Token");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxrh(dxjt dxjtVar, dxgy dxgyVar, String str, dxlw dxlwVar, Context context, String str2, fcyh fcyhVar, fdjx fdjxVar) {
        dxlwVar.getClass();
        context.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        this.g = dxjtVar;
        this.h = dxgyVar;
        this.i = str;
        this.j = dxlwVar;
        this.k = context;
        this.l = str2;
        this.m = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxqr
    public final Object a(List list, String str, evfy evfyVar, fcxy fcxyVar) {
        return fdin.a(this.m, new dxrf(this, list, str, evfyVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxqr
    public final Object b(dxvi dxviVar, String str, evgj evgjVar, fcxy fcxyVar) {
        return fdin.a(this.m, new dxrg(this, dxviVar, str, evgjVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ea, code lost:
    
        if (r13 == r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0204, code lost:
    
        if (r10 != r1) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(evfx evfxVar, String str, dxhe dxheVar, boolean z, fcxy fcxyVar) throws Throwable {
        dxqx dxqxVar;
        dxvi dxviVarS;
        Object objJ;
        dxft dxftVar;
        String strN;
        if (fcxyVar instanceof dxqx) {
            dxqxVar = (dxqx) fcxyVar;
            int i = dxqxVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxqxVar.d = i - Integer.MIN_VALUE;
            } else {
                dxqxVar = new dxqx(this, fcxyVar);
            }
        }
        Object objJ2 = dxqxVar.b;
        Object obj = fcyl.a;
        int i2 = dxqxVar.d;
        if (i2 == 0) {
            fctl.b(objJ2);
            dxviVarS = dxheVar.s();
            if (dxviVarS instanceof dxvp) {
                String str2 = ((dxvp) dxviVarS).a;
                dxqxVar.e = evfxVar;
                dxqxVar.a = dxheVar;
                dxqxVar.d = 1;
                objJ2 = j(str2, dxviVarS, z, dxqxVar);
            } else {
                if (!(dxviVarS instanceof dxvl)) {
                    if (dxviVarS instanceof dxvn) {
                        return new fcti(evfxVar, new dxfp(new IllegalArgumentException("fitbitAuthDataProvider not found, can't get fitbit auth token."), 30));
                    }
                    if (dxviVarS instanceof dxwh) {
                        if (str == null) {
                            return new fcti(evfxVar, new dxfq(new IllegalArgumentException("Zwieback ID must not be null when registering Zwieback"), 33));
                        }
                        evgc evgcVarA = evgb.a((evfw) evfxVar.toBuilder());
                        evhr evhrVar = (evhr) evgcVarA.b().toBuilder();
                        evhrVar.getClass();
                        evib evibVar = (evib) evic.a.createBuilder();
                        evibVar.getClass();
                        evibVar.copyOnWrite();
                        evic evicVar = (evic) evibVar.instance;
                        evicVar.b |= 1;
                        evicVar.c = str;
                        evsn evsnVarBuild = evibVar.build();
                        evsnVarBuild.getClass();
                        evhrVar.copyOnWrite();
                        evhs evhsVar = (evhs) evhrVar.instance;
                        evhsVar.c = (evic) evsnVarBuild;
                        evhsVar.b = 2;
                        evgcVarA.c(evht.a(evhrVar));
                        return new fcti(evgcVarA.a(), new dxfx(fctx.a));
                    }
                    if (!(dxviVarS instanceof dxwf)) {
                        throw new fctg();
                    }
                    if (str == null) {
                        return new fcti(evfxVar, new dxfp(new IllegalArgumentException("Visitor ID must not be null when registering YouTube Visitor account"), 32));
                    }
                    evgc evgcVarA2 = evgb.a((evfw) evfxVar.toBuilder());
                    evhr evhrVar2 = (evhr) evgcVarA2.b().toBuilder();
                    evhrVar2.getClass();
                    evhz evhzVar = (evhz) evia.a.createBuilder();
                    evhzVar.getClass();
                    evhzVar.copyOnWrite();
                    evia eviaVar = (evia) evhzVar.instance;
                    eviaVar.b |= 1;
                    eviaVar.c = str;
                    evsn evsnVarBuild2 = evhzVar.build();
                    evsnVarBuild2.getClass();
                    evhrVar2.copyOnWrite();
                    evhs evhsVar2 = (evhs) evhrVar2.instance;
                    evhsVar2.c = (evia) evsnVarBuild2;
                    evhsVar2.b = 4;
                    evgcVarA2.c(evht.a(evhrVar2));
                    return new fcti(evgcVarA2.a(), new dxfx(fctx.a));
                }
                String strK = dxheVar.k();
                if (strK == null || strK.length() == 0) {
                    return new fcti(evfxVar, new dxfp(new IllegalStateException("No actual account name found for delegated Gaia account"), 31));
                }
                dxqxVar.e = evfxVar;
                dxqxVar.a = dxviVarS;
                dxqxVar.d = 2;
                objJ = j(strK, dxviVarS, z, dxqxVar);
            }
            return obj;
        }
        if (i2 == 1) {
            dxheVar = (dxhe) dxqxVar.a;
            evfxVar = dxqxVar.e;
            fctl.b(objJ2);
            dxftVar = (dxft) objJ2;
            if (!(dxftVar instanceof dxfo)) {
                Object objC = dxftVar.c();
                if (objC == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                evgc evgcVarA3 = evgb.a((evfw) evfxVar.toBuilder());
                evhr evhrVar3 = (evhr) evgcVarA3.b().toBuilder();
                evhrVar3.getClass();
                evfn evfnVar = (evfn) evfo.a.createBuilder();
                evfnVar.getClass();
                evfnVar.copyOnWrite();
                evfo evfoVar = (evfo) evfnVar.instance;
                evfoVar.b |= 1;
                evfoVar.c = (String) objC;
                evsn evsnVarBuild3 = evfnVar.build();
                evsnVarBuild3.getClass();
                evhrVar3.copyOnWrite();
                evhs evhsVar3 = (evhs) evhrVar3.instance;
                evhsVar3.c = (evfo) evsnVarBuild3;
                evhsVar3.b = 1;
                evgcVarA3.c(evht.a(evhrVar3));
                return new fcti(evgcVarA3.a(), new dxfx(fctx.a));
            }
            if (fbdf.b() && (strN = dxheVar.n()) != null && strN.length() != 0) {
                evgc evgcVarA4 = evgb.a((evfw) evfxVar.toBuilder());
                evhr evhrVar4 = (evhr) evgcVarA4.b().toBuilder();
                evhrVar4.getClass();
                evfp evfpVar = (evfp) evfq.a.createBuilder();
                evfpVar.getClass();
                String strN2 = dxheVar.n();
                strN2.getClass();
                evfpVar.copyOnWrite();
                evfq evfqVar = (evfq) evfpVar.instance;
                evfqVar.b |= 1;
                evfqVar.c = strN2;
                String message = ((dxfo) dxftVar).a().getMessage();
                if (message != null) {
                    evfpVar.copyOnWrite();
                    evfq evfqVar2 = (evfq) evfpVar.instance;
                    evfqVar2.b |= 2;
                    evfqVar2.d = message;
                }
                evsn evsnVarBuild4 = evfpVar.build();
                evsnVarBuild4.getClass();
                evhrVar4.copyOnWrite();
                evhs evhsVar4 = (evhs) evhrVar4.instance;
                evhsVar4.c = (evfq) evsnVarBuild4;
                evhsVar4.b = 6;
                evgcVarA4.c(evht.a(evhrVar4));
                return new fcti(evgcVarA4.a(), dxftVar);
            }
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                evfx evfxVar2 = dxqxVar.e;
                fctl.b(objJ2);
                dxft dxftVar2 = (dxft) objJ2;
                if (!(dxftVar2 instanceof dxfx)) {
                    if (dxftVar2 instanceof dxfo) {
                        return new fcti(evfxVar2, (dxfo) dxftVar2);
                    }
                    throw new fctg();
                }
                String str3 = (String) ((dxfx) dxftVar2).a;
                evgc evgcVarA5 = evgb.a((evfw) evfxVar2.toBuilder());
                evhr evhrVar5 = (evhr) evgcVarA5.b().toBuilder();
                evhrVar5.getClass();
                evfl evflVar = (evfl) evfm.a.createBuilder();
                evflVar.getClass();
                str3.getClass();
                evflVar.copyOnWrite();
                evfm evfmVar = (evfm) evflVar.instance;
                evfmVar.b |= 1;
                evfmVar.c = str3;
                evsn evsnVarBuild5 = evflVar.build();
                evsnVarBuild5.getClass();
                evhrVar5.copyOnWrite();
                evhs evhsVar5 = (evhs) evhrVar5.instance;
                evhsVar5.c = (evfm) evsnVarBuild5;
                evhsVar5.b = 5;
                evgcVarA5.c(evht.a(evhrVar5));
                return new fcti(evgcVarA5.a(), new dxfx(fctx.a));
            }
            dxvi dxviVar = (dxvi) dxqxVar.a;
            evfx evfxVar3 = dxqxVar.e;
            fctl.b(objJ2);
            dxviVarS = dxviVar;
            evfxVar = evfxVar3;
            objJ = objJ2;
            dxft dxftVar3 = (dxft) objJ;
            if (!(dxftVar3 instanceof dxfo)) {
                Object objC2 = dxftVar3.c();
                if (objC2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                evgc evgcVarA6 = evgb.a((evfw) evfxVar.toBuilder());
                evhr evhrVar6 = (evhr) evgcVarA6.b().toBuilder();
                evhrVar6.getClass();
                evfc evfcVar = (evfc) evfd.a.createBuilder();
                evfcVar.getClass();
                evfcVar.copyOnWrite();
                evfd evfdVar = (evfd) evfcVar.instance;
                evfdVar.b |= 1;
                evfdVar.c = (String) objC2;
                String str4 = ((dxvl) dxviVarS).a;
                evfcVar.copyOnWrite();
                evfd evfdVar2 = (evfd) evfcVar.instance;
                evfdVar2.b |= 2;
                evfdVar2.d = str4;
                evsn evsnVarBuild6 = evfcVar.build();
                evsnVarBuild6.getClass();
                evhrVar6.copyOnWrite();
                evhs evhsVar6 = (evhs) evhrVar6.instance;
                evhsVar6.c = (evfd) evsnVarBuild6;
                evhsVar6.b = 3;
                evgcVarA6.c(evht.a(evhrVar6));
                return new fcti(evgcVarA6.a(), new dxfx(fctx.a));
            }
            dxftVar = dxftVar3;
        }
        return new fcti(evfxVar, dxftVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ee -> B:36:0x00f2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(List list, String str, evfy evfyVar, boolean z, fcxy fcxyVar) throws Throwable {
        dxqy dxqyVar;
        boolean z2;
        ArrayList arrayList;
        dxqy dxqyVar2;
        LinkedHashMap linkedHashMap;
        Iterator it;
        String str2;
        evfy evfyVar2;
        List list2;
        evfy evfyVarA;
        if (fcxyVar instanceof dxqy) {
            dxqyVar = (dxqy) fcxyVar;
            int i = dxqyVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxqyVar.i = i - Integer.MIN_VALUE;
            } else {
                dxqyVar = new dxqy(this, fcxyVar);
            }
        }
        Object obj = dxqyVar.g;
        Object obj2 = fcyl.a;
        int i2 = dxqyVar.i;
        if (i2 == 0) {
            fctl.b(obj);
            if (evfyVar.f.size() != list.size()) {
                return new dxfp(new IllegalStateException("GNP accounts list must match registrations list in size and order"), 34);
            }
            ArrayList arrayList2 = new ArrayList();
            z2 = z;
            arrayList = arrayList2;
            dxqyVar2 = dxqyVar;
            linkedHashMap = new LinkedHashMap();
            it = evfyVar.f.iterator();
            str2 = str;
            evfyVar2 = evfyVar;
            list2 = list;
            int i3 = 0;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = dxqyVar.f;
            Object obj3 = dxqyVar.e;
            Object obj4 = dxqyVar.d;
            Object obj5 = dxqyVar.c;
            Object obj6 = dxqyVar.b;
            evfy evfyVar3 = dxqyVar.k;
            String str3 = dxqyVar.j;
            Object obj7 = dxqyVar.a;
            fctl.b(obj);
            z2 = z3;
            list2 = obj7;
            arrayList = obj6;
            dxqy dxqyVar3 = dxqyVar;
            it = obj4;
            str2 = str3;
            linkedHashMap = obj5;
            fcti fctiVar = (fcti) obj;
            evfx evfxVar = (evfx) fctiVar.a;
            dxft dxftVar = (dxft) fctiVar.b;
            linkedHashMap.put(((dxhe) obj3).s(), dxftVar);
            if (dxftVar.i()) {
                arrayList.add(evfxVar);
            } else {
                if (!fbdf.b()) {
                    dxftVar.getClass();
                    return (dxfo) dxftVar;
                }
                evhs evhsVar = evfxVar.d;
                if (evhsVar == null) {
                    evhsVar = evhs.a;
                }
                if (evhsVar.b != 0) {
                    arrayList.add(evfxVar);
                }
            }
            evfyVar2 = evfyVar3;
            dxqyVar2 = dxqyVar3;
            int i32 = 0;
            if (it.hasNext()) {
                evfx evfxVar2 = (evfx) it.next();
                evfxVar2.getClass();
                Object obj8 = null;
                for (Object obj9 : list2) {
                    if (fdbq.f(String.valueOf(((dxhe) obj9).e()), evfxVar2.h)) {
                        if (i32 != 0) {
                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                        }
                        obj8 = obj9;
                        i32 = 1;
                    }
                }
                if (i32 == 0) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                dxhe dxheVar = (dxhe) obj8;
                dxqyVar2.a = list2;
                dxqyVar2.j = str2;
                dxqyVar2.k = evfyVar2;
                dxqyVar2.b = arrayList;
                dxqyVar2.c = linkedHashMap;
                dxqyVar2.d = it;
                dxqyVar2.e = dxheVar;
                dxqyVar2.f = z2;
                dxqyVar2.i = 1;
                Object objC = c(evfxVar2, str2, dxheVar, z2, dxqyVar2);
                if (objC == obj2) {
                    return obj2;
                }
                dxqyVar3 = dxqyVar2;
                evfyVar3 = evfyVar2;
                obj = objC;
                obj3 = dxheVar;
                fcti fctiVar2 = (fcti) obj;
                evfx evfxVar3 = (evfx) fctiVar2.a;
                dxft dxftVar2 = (dxft) fctiVar2.b;
                linkedHashMap.put(((dxhe) obj3).s(), dxftVar2);
                if (dxftVar2.i()) {
                }
                evfyVar2 = evfyVar3;
                dxqyVar2 = dxqyVar3;
                int i322 = 0;
                if (it.hasNext()) {
                    if (fbdf.b()) {
                        evga evgaVarA = evfz.a((evfv) evfyVar2.toBuilder());
                        evgaVarA.b();
                        evgaVarA.d();
                        evgaVarA.b();
                        evgaVarA.c(arrayList);
                        evfyVarA = evgaVarA.a();
                    } else {
                        evga evgaVarA2 = evfz.a((evfv) evfyVar2.toBuilder());
                        for (Object obj10 : arrayList) {
                            int i4 = i322 + 1;
                            if (i322 < 0) {
                                fcva.m();
                            }
                            evfx evfxVar4 = (evfx) obj10;
                            evgaVarA2.b();
                            evfxVar4.getClass();
                            evfv evfvVar = evgaVarA2.a;
                            evfvVar.copyOnWrite();
                            evfy evfyVar4 = (evfy) evfvVar.instance;
                            evfy evfyVar5 = evfy.a;
                            evfyVar4.a();
                            evfyVar4.f.set(i322, evfxVar4);
                            i322 = i4;
                        }
                        evfyVarA = evgaVarA2.a();
                    }
                    return new dxfx(new fcti(evfyVarA, linkedHashMap));
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(dxjv dxjvVar, dxvi dxviVar, String str, boolean z, fcxy fcxyVar) throws Throwable {
        dxqz dxqzVar;
        if (fcxyVar instanceof dxqz) {
            dxqzVar = (dxqz) fcxyVar;
            int i = dxqzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxqzVar.c = i - Integer.MIN_VALUE;
            } else {
                dxqzVar = new dxqz(this, fcxyVar);
            }
        }
        Object objJ = dxqzVar.a;
        Object obj = fcyl.a;
        int i2 = dxqzVar.c;
        if (i2 == 0) {
            fctl.b(objJ);
            if (dxviVar instanceof dxwf) {
                return new dxfp(new UnsupportedOperationException("YouTube visitor isn't supported for this operation"), 16);
            }
            if (dxviVar instanceof dxvl) {
                return new dxfp(new UnsupportedOperationException("Delegated Gaia isn't supported for this operation"), 16);
            }
            if (dxviVar instanceof dxvn) {
                return new dxfp(new UnsupportedOperationException("Fitbit isn't supported for this operation"), 16);
            }
            if (dxviVar instanceof dxvp) {
                String str2 = ((dxvp) dxviVar).a;
                if (str2.length() > 0) {
                    dxqzVar.d = (dxjp) dxjvVar;
                    dxqzVar.c = 1;
                    objJ = j(str2, dxviVar, z, dxqzVar);
                    if (objJ == obj) {
                        return obj;
                    }
                }
            }
            if (dxviVar instanceof dxwh) {
                if (str == null) {
                    return new dxfq(new IllegalArgumentException("Zwieback ID must not be null when syncing Zwieback"), 33);
                }
                dxjvVar.c(f, "NID=".concat(str));
            }
            String str3 = ((dxgw) this.h).e;
            if (str3 == null || str3.length() == 0) {
                return new dxfp(new IllegalStateException("One of Account Name, Zwieback or API Key must be set."), 16);
            }
            dxjvVar.c(b, str3);
            String str4 = this.l;
            if (str4 != null && str4.length() != 0) {
                dxjvVar.c(d, this.k.getPackageName());
                dxjvVar.c(c, str4);
            }
            return new dxfx(fctx.a);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dxjvVar = dxqzVar.d;
        fctl.b(objJ);
        dxft dxftVar = (dxft) objJ;
        if (!(dxftVar instanceof dxfx)) {
            dxftVar.getClass();
            return (dxfo) dxftVar;
        }
        dxju dxjuVar = e;
        Object obj2 = ((dxfx) dxftVar).a;
        Objects.toString(obj2);
        dxjvVar.c(dxjuVar, "Bearer ".concat(String.valueOf(obj2)));
        return new dxfx(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(dxvi dxviVar, String str, URL url, evuh evuhVar, boolean z, fcxy fcxyVar) throws Throwable {
        dxra dxraVar;
        dxjp dxjpVar;
        if (fcxyVar instanceof dxra) {
            dxraVar = (dxra) fcxyVar;
            int i = dxraVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxraVar.c = i - Integer.MIN_VALUE;
            } else {
                dxraVar = new dxra(this, fcxyVar);
            }
        }
        dxra dxraVar2 = dxraVar;
        Object objE = dxraVar2.a;
        Object obj = fcyl.a;
        int i2 = dxraVar2.c;
        if (i2 == 0) {
            fctl.b(objE);
            dxjp dxjpVar2 = new dxjp();
            dxjpVar2.e = 1;
            dxjpVar2.c = new HashMap();
            dxjpVar2.e = 2;
            if (url == null) {
                throw new NullPointerException("Null url");
            }
            dxjpVar2.a = url;
            dxjpVar2.b = "application/x-protobuf";
            dxjpVar2.d = evuhVar.toByteArray();
            dxraVar2.d = dxjpVar2;
            dxraVar2.c = 1;
            objE = e(dxjpVar2, dxviVar, str, z, dxraVar2);
            if (objE == obj) {
                return obj;
            }
            dxjpVar = dxjpVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dxjpVar = dxraVar2.d;
            fctl.b(objE);
        }
        dxft dxftVar = (dxft) objE;
        if (!dxftVar.g()) {
            return new dxfx(dxjpVar.a());
        }
        dxftVar.getClass();
        return (dxfo) dxftVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(List list, String str, evfy evfyVar, boolean z, fcxy fcxyVar) {
        dxrb dxrbVar;
        dxrh dxrhVar;
        boolean z2;
        evfy evfyVar2;
        Map map;
        dxft dxftVar;
        if (fcxyVar instanceof dxrb) {
            dxrbVar = (dxrb) fcxyVar;
            int i = dxrbVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxrbVar.e = i - Integer.MIN_VALUE;
            } else {
                dxrbVar = new dxrb(this, fcxyVar);
            }
        }
        dxrb dxrbVar2 = dxrbVar;
        Object objD = dxrbVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = dxrbVar2.e;
        if (i2 == 0) {
            fctl.b(objD);
            dxrbVar2.a = z;
            dxrbVar2.e = 1;
            dxrhVar = this;
            objD = dxrhVar.d(list, str, evfyVar, z, dxrbVar2);
            if (objD != fcylVar) {
                z2 = z;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = dxrbVar2.b;
            evfyVar2 = dxrbVar2.f;
            fctl.b(objD);
            map = obj;
            dxftVar = (dxft) objD;
            if (dxftVar instanceof dxfx) {
                dxftVar.getClass();
                return (dxfo) dxftVar;
            }
            Object obj2 = ((dxfx) dxftVar).a;
            obj2.getClass();
            return new dxfx(new dxnq(evfyVar2, (evgg) obj2, map));
        }
        z2 = dxrbVar2.a;
        fctl.b(objD);
        dxrhVar = this;
        dxft dxftVar2 = (dxft) objD;
        URL urlK = k("/v1/multiloginupdate");
        if (!(dxftVar2 instanceof dxfx)) {
            dxftVar2.getClass();
            return (dxfo) dxftVar2;
        }
        fcti fctiVar = (fcti) ((dxfx) dxftVar2).a;
        evfy evfyVar3 = (evfy) fctiVar.a;
        Map map2 = (Map) fctiVar.b;
        evgg evggVar = evgg.a;
        evggVar.getClass();
        dxrbVar2.f = evfyVar3;
        dxrbVar2.b = map2;
        dxrbVar2.e = 2;
        objD = dxrhVar.h(null, null, urlK, evfyVar3, evggVar, z2, dxrbVar2);
        if (objD != fcylVar) {
            evfyVar2 = evfyVar3;
            map = map2;
            dxftVar = (dxft) objD;
            if (dxftVar instanceof dxfx) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v29, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r12v37, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v40, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v35, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(dxvi dxviVar, String str, URL url, evuh evuhVar, evuh evuhVar2, boolean z, fcxy fcxyVar) throws Throwable {
        dxrc dxrcVar;
        evuh evuhVar3;
        Object objF;
        evuh evuhVar4;
        dxjz dxjzVar;
        exmw exmwVar;
        if (fcxyVar instanceof dxrc) {
            dxrcVar = (dxrc) fcxyVar;
            int i = dxrcVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxrcVar.e = i - Integer.MIN_VALUE;
            } else {
                dxrcVar = new dxrc(this, fcxyVar);
            }
        }
        dxrc dxrcVar2 = dxrcVar;
        Object obj = dxrcVar2.c;
        Object obj2 = fcyl.a;
        int i2 = dxrcVar2.e;
        if (i2 == 0) {
            fctl.b(obj);
            dxrcVar2.a = dxviVar;
            evuhVar3 = evuhVar2;
            dxrcVar2.b = evuhVar3;
            dxrcVar2.e = 1;
            objF = f(dxviVar, str, url, evuhVar, z, dxrcVar2);
            if (objF != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = dxrcVar2.b;
            fctl.b(obj);
            evuhVar4 = obj3;
            dxjzVar = (dxjz) obj;
            dxjzVar.getClass();
            if (dxjzVar.g() != null) {
                try {
                    Object objH = evuhVar4.getParserForType().h(dxjzVar.d());
                    objH.getClass();
                    return new dxfx(objH);
                } catch (evtj e2) {
                    return new dxfp(new dxqg(e2), 38);
                }
            }
            byte[] bArrD = dxjzVar.d();
            Integer numB = dxjzVar.b();
            if (numB != null && numB.intValue() == 409 && bArrD != null) {
                exmy exmyVar = (exmy) evsn.parseFrom(exmy.a, bArrD);
                exmyVar.getClass();
                if (exmyVar.d.isEmpty()) {
                    ((eksl) a.j()).q("Got a conflict result with a status proto, but details are empty.");
                } else {
                    try {
                        exmwVar = (exmw) evsn.parseFrom(exmw.a, ((evqe) exmyVar.d.get(0)).c);
                    } catch (Exception unused) {
                        exmwVar = null;
                    }
                    if (fdbq.f(exmwVar != null ? exmwVar.c : null, "notifications-pa.googleapis.com") && fdbq.f(exmwVar.b, "TOKEN_ALREADY_IN_USE")) {
                        Throwable thG = dxjzVar.g();
                        if (thG != null) {
                            return new dxqo(thG);
                        }
                        throw new IllegalArgumentException("Required value was null.");
                    }
                }
            }
            Throwable thG2 = dxjzVar.g();
            if (thG2 == null || (!(thG2 instanceof SocketException) && !(thG2 instanceof UnknownHostException) && !(thG2 instanceof SSLException) && (!(thG2 instanceof dxka) || ((dxka) thG2).a != 401))) {
                Throwable thG3 = dxjzVar.g();
                if (thG3 == null) {
                    thG3 = new dxqg();
                }
                return new dxqk(thG3);
            }
            Integer numB2 = dxjzVar.b();
            if (numB2 != null && numB2.intValue() == 401) {
                Throwable thG4 = dxjzVar.g();
                if (thG4 != null) {
                    return new dxqm(thG4);
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            Throwable thG5 = dxjzVar.g();
            if (thG5 == null) {
                thG5 = new dxqg();
            }
            return new dxql(thG5);
        }
        Object obj4 = dxrcVar2.b;
        Object obj5 = dxrcVar2.a;
        fctl.b(obj);
        evuhVar3 = obj4;
        dxviVar = obj5;
        objF = obj;
        dxft dxftVar = (dxft) objF;
        if (!(dxftVar instanceof dxfx)) {
            dxftVar.getClass();
            return (dxfo) dxftVar;
        }
        ListenableFuture listenableFutureA = this.g.a((dxjx) ((dxfx) dxftVar).a);
        listenableFutureA.getClass();
        dxrcVar2.a = dxviVar;
        dxrcVar2.b = evuhVar3;
        dxrcVar2.e = 2;
        Object objC = fdxs.c(listenableFutureA, dxrcVar2);
        if (objC != obj2) {
            evuh evuhVar5 = evuhVar3;
            obj = objC;
            evuhVar4 = evuhVar5;
            dxjzVar = (dxjz) obj;
            dxjzVar.getClass();
            if (dxjzVar.g() != null) {
            }
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(dxvi dxviVar, String str, URL url, evuh evuhVar, evuh evuhVar2, fcxy fcxyVar) {
        dxrd dxrdVar;
        dxvi dxviVar2;
        String str2;
        evuh evuhVar3;
        evuh evuhVar4;
        if (fcxyVar instanceof dxrd) {
            dxrdVar = (dxrd) fcxyVar;
            int i = dxrdVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxrdVar.d = i - Integer.MIN_VALUE;
            } else {
                dxrdVar = new dxrd(this, fcxyVar);
            }
        }
        dxrd dxrdVar2 = dxrdVar;
        Object objH = dxrdVar2.b;
        Object obj = fcyl.a;
        int i2 = dxrdVar2.d;
        if (i2 == 0) {
            fctl.b(objH);
            dxrdVar2.a = dxviVar;
            dxrdVar2.e = str;
            dxrdVar2.f = url;
            dxrdVar2.g = (evgj) evuhVar;
            dxrdVar2.h = (evgm) evuhVar2;
            dxrdVar2.d = 1;
            objH = h(dxviVar, str, url, evuhVar, evuhVar2, false, dxrdVar2);
            if (objH != obj) {
                dxviVar2 = dxviVar;
                str2 = str;
                evuhVar3 = evuhVar;
                evuhVar4 = evuhVar2;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objH);
            return objH;
        }
        evuh evuhVar5 = dxrdVar2.h;
        evuh evuhVar6 = dxrdVar2.g;
        url = dxrdVar2.f;
        String str3 = dxrdVar2.e;
        Object obj2 = dxrdVar2.a;
        fctl.b(objH);
        evuhVar4 = evuhVar5;
        evuhVar3 = evuhVar6;
        str2 = str3;
        dxviVar2 = obj2;
        URL url2 = url;
        dxft dxftVar = (dxft) objH;
        if (!(dxftVar instanceof dxqm)) {
            return dxftVar;
        }
        dxrdVar2.a = null;
        dxrdVar2.e = null;
        dxrdVar2.f = null;
        dxrdVar2.g = null;
        dxrdVar2.h = null;
        dxrdVar2.d = 2;
        Object objH2 = h(dxviVar2, str2, url2, evuhVar3, evuhVar4, true, dxrdVar2);
        return objH2 == obj ? obj : objH2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r9 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r9 == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, dxvi dxviVar, boolean z, fcxy fcxyVar) throws Throwable {
        dxre dxreVar;
        dxvi dxviVar2;
        dxft dxftVar;
        dxvi dxviVar3;
        dxvi dxviVar4;
        if (fcxyVar instanceof dxre) {
            dxreVar = (dxre) fcxyVar;
            int i = dxreVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxreVar.d = i - Integer.MIN_VALUE;
            } else {
                dxreVar = new dxre(this, fcxyVar);
            }
        }
        Object objB = dxreVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dxreVar.d;
        if (i2 == 0) {
            fctl.b(objB);
            if (z) {
                dxlw dxlwVar = this.j;
                dxreVar.a = dxviVar;
                dxreVar.d = 1;
                objB = dxlwVar.c(str, dxreVar);
                dxviVar2 = dxviVar;
            } else {
                dxlw dxlwVar2 = this.j;
                dxreVar.a = dxviVar;
                dxreVar.d = 2;
                objB = dxlwVar2.b(str, "oauth2:https://www.googleapis.com/auth/notifications", dxreVar);
                dxviVar4 = dxviVar;
            }
            return fcylVar;
        }
        if (i2 == 1) {
            Object obj = dxreVar.a;
            fctl.b(objB);
            dxviVar2 = obj;
            dxftVar = (dxft) objB;
            dxviVar3 = dxviVar2;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = dxreVar.a;
            fctl.b(objB);
            dxviVar4 = obj2;
            dxftVar = (dxft) objB;
            dxviVar3 = dxviVar4;
        }
        if (dxftVar instanceof dxlt) {
            dxlt dxltVar = (dxlt) dxftVar;
            return new dxqj(dxltVar.a, dxviVar3, dxltVar.b);
        }
        if (dxftVar instanceof dxlr) {
            dxlr dxlrVar = (dxlr) dxftVar;
            return new dxqh(dxlrVar.a, dxviVar3, dxlrVar.b);
        }
        if (!(dxftVar instanceof dxls)) {
            return dxftVar;
        }
        dxls dxlsVar = (dxls) dxftVar;
        return new dxqh(dxlsVar.a, dxviVar3, dxlsVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final URL k(String str) {
        return new URL(this.i.concat(str));
    }
}
