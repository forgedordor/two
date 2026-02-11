package com.google.android.libraries.places.api.net.kotlin;

import defpackage.deep;
import defpackage.defn;
import defpackage.earv;
import defpackage.eask;
import defpackage.easz;
import defpackage.eatg;
import defpackage.eatj;
import defpackage.eatw;
import defpackage.eatz;
import defpackage.eauc;
import defpackage.eaud;
import defpackage.eauf;
import defpackage.eaug;
import defpackage.eaui;
import defpackage.eauj;
import defpackage.eaul;
import defpackage.eauo;
import defpackage.eaus;
import defpackage.eaut;
import defpackage.eauw;
import defpackage.eaux;
import defpackage.eauy;
import defpackage.eauz;
import defpackage.eava;
import defpackage.eavb;
import defpackage.eavc;
import defpackage.eave;
import defpackage.eavf;
import defpackage.eavh;
import defpackage.eavk;
import defpackage.eavn;
import defpackage.eavo;
import defpackage.eavq;
import defpackage.eavr;
import defpackage.eavt;
import defpackage.eavu;
import defpackage.eavx;
import defpackage.eawb;
import defpackage.eawc;
import defpackage.eawd;
import defpackage.eawe;
import defpackage.eawf;
import defpackage.eawg;
import defpackage.eawh;
import defpackage.eawi;
import defpackage.eawj;
import defpackage.ejwl;
import defpackage.ekgb;
import defpackage.fctl;
import defpackage.fctx;
import defpackage.fcxy;
import defpackage.fcyl;
import defpackage.fdap;
import defpackage.febo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class PlacesClientKt {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitFetchPhoto(eavo eavoVar, easz easzVar, fdap<? super eauw, fctx> fdapVar, fcxy<? super eauy> fcxyVar) throws Exception {
        eawb eawbVar;
        if (fcxyVar instanceof eawb) {
            eawbVar = (eawb) fcxyVar;
            int i = eawbVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                eawbVar.b = i - Integer.MIN_VALUE;
            } else {
                eawbVar = new eawb(fcxyVar);
            }
        }
        Object objB = eawbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eawbVar.b;
        if (i2 == 0) {
            fctl.b(objB);
            deep deepVar = new deep();
            eauw eauwVarE = eaux.e(easzVar);
            ((eatw) eauwVarE).d = deepVar.a;
            fdapVar.invoke(eauwVarE);
            defn defnVarD = eavoVar.d(eauwVarE.g(), 3);
            eawbVar.b = 1;
            objB = febo.b(defnVarD, deepVar, eawbVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        objB.getClass();
        return objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitFetchPlace(eavo eavoVar, String str, List<? extends eatg> list, fdap<? super eauz, fctx> fdapVar, fcxy<? super eavb> fcxyVar) throws Exception {
        eawc eawcVar;
        if (fcxyVar instanceof eawc) {
            eawcVar = (eawc) fcxyVar;
            int i = eawcVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                eawcVar.b = i - Integer.MIN_VALUE;
            } else {
                eawcVar = new eawc(fcxyVar);
            }
        }
        Object objB = eawcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eawcVar.b;
        if (i2 == 0) {
            fctl.b(objB);
            deep deepVar = new deep();
            eauz eauzVarF = eava.f(str, list);
            ((eatz) eauzVarF).b = deepVar.a;
            fdapVar.invoke(eauzVarF);
            defn defnVarE = eavoVar.e(eauzVarF.c(), 3);
            eawcVar.b = 1;
            objB = febo.b(defnVarE, deepVar, eawcVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        objB.getClass();
        return objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitFetchResolvedPhotoUri(eavo eavoVar, easz easzVar, fdap<? super eavc, fctx> fdapVar, fcxy<? super eave> fcxyVar) throws Exception {
        eawd eawdVar;
        if (fcxyVar instanceof eawd) {
            eawdVar = (eawd) fcxyVar;
            int i = eawdVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                eawdVar.b = i - Integer.MIN_VALUE;
            } else {
                eawdVar = new eawd(fcxyVar);
            }
        }
        Object objB = eawdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eawdVar.b;
        if (i2 == 0) {
            fctl.b(objB);
            deep deepVar = new deep();
            eauc eaucVar = new eauc();
            if (easzVar == null) {
                throw new NullPointerException("Null photoMetadata");
            }
            eaucVar.c = easzVar;
            eaucVar.d = deepVar.a;
            fdapVar.invoke(eaucVar);
            easz easzVar2 = eaucVar.c;
            if (easzVar2 == null) {
                throw new IllegalStateException("Property \"photoMetadata\" has not been set");
            }
            Integer num = eaucVar.a;
            Integer num2 = eaucVar.b;
            ejwl.b(easzVar2.e() != null, "To construct the FetchResolvedPhotoUriRequest, the provided PhotoMetadata must be fetched from Places API (New). You must first call initializeWithNewPlacesApiEnabled to initialize the PlaceClient and retrieve the PhotoMetadata. Once you have the PhotoMetadata, you must pass it into the FetchResolvedPhotoUriRequest.");
            if (num != null) {
                ejwl.f(num.intValue() > 0, "Max width must not be < 1, but was: %s.", num);
                ejwl.t(num.intValue() <= 4800, "Max width must not be > %s, but was: %s.", num);
            }
            if (num2 != null) {
                ejwl.f(num2.intValue() > 0, "Max height must not be < 1, but was: %s.", num2);
                ejwl.t(num2.intValue() <= 4800, "Max height must not be > %s, but was: %s.", num2);
            }
            if (num == null && num2 == null) {
                int iB = easzVar2.b();
                if (iB > 0) {
                    eaucVar.a = Integer.valueOf(Math.min(4800, iB));
                }
                int iA = easzVar2.a();
                if (iA > 0) {
                    eaucVar.b = Integer.valueOf(Math.min(4800, iA));
                }
            }
            ejwl.m((eaucVar.a == null && eaucVar.b == null) ? false : true, "Must include max width or max height in the request.");
            easz easzVar3 = eaucVar.c;
            if (easzVar3 == null) {
                throw new IllegalStateException("Missing required properties: photoMetadata");
            }
            defn defnVarG = eavoVar.g(new eaud(eaucVar.a, eaucVar.b, easzVar3, eaucVar.d));
            eawdVar.b = 1;
            objB = febo.b(defnVarG, deepVar, eawdVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        objB.getClass();
        return objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitFindAutocompletePredictions(eavo eavoVar, fdap<? super eavf, fctx> fdapVar, fcxy<? super eavh> fcxyVar) throws Exception {
        eawe eaweVar;
        List list;
        List list2;
        if (fcxyVar instanceof eawe) {
            eaweVar = (eawe) fcxyVar;
            int i = eaweVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                eaweVar.b = i - Integer.MIN_VALUE;
            } else {
                eaweVar = new eawe(fcxyVar);
            }
        }
        Object objB = eaweVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eaweVar.b;
        if (i2 == 0) {
            fctl.b(objB);
            deep deepVar = new deep();
            eauf eaufVar = new eauf();
            eaufVar.a(new ArrayList());
            eaufVar.b(new ArrayList());
            eaufVar.d = (byte) 1;
            eaufVar.c = deepVar.a;
            fdapVar.invoke(eaufVar);
            List list3 = eaufVar.a;
            if (list3 == null) {
                throw new IllegalStateException("Property \"countries\" has not been set");
            }
            eaufVar.a(ekgb.n(list3));
            List list4 = eaufVar.b;
            if (list4 == null) {
                throw new IllegalStateException("Property \"typesFilter\" has not been set");
            }
            eaufVar.b(ekgb.n(list4));
            if (eaufVar.d != 1 || (list = eaufVar.a) == null || (list2 = eaufVar.b) == null) {
                StringBuilder sb = new StringBuilder();
                if (eaufVar.a == null) {
                    sb.append(" countries");
                }
                if (eaufVar.b == null) {
                    sb.append(" typesFilter");
                }
                if (eaufVar.d == 0) {
                    sb.append(" pureServiceAreaBusinessesIncluded");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
            }
            defn defnVarH = eavoVar.h(new eaug(list, list2, eaufVar.c));
            eaweVar.b = 1;
            objB = febo.b(defnVarH, deepVar, eaweVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        objB.getClass();
        return objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitFindCurrentPlace(eavo eavoVar, List<? extends eatg> list, fcxy<? super eavk> fcxyVar) throws Exception {
        eawf eawfVar;
        if (fcxyVar instanceof eawf) {
            eawfVar = (eawf) fcxyVar;
            int i = eawfVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                eawfVar.b = i - Integer.MIN_VALUE;
            } else {
                eawfVar = new eawf(fcxyVar);
            }
        }
        Object objB = eawfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eawfVar.b;
        if (i2 == 0) {
            fctl.b(objB);
            final deep deepVar = new deep();
            fdap fdapVar = new fdap() { // from class: eavy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    eavi eaviVar = (eavi) obj;
                    eaviVar.getClass();
                    eaviVar.b(deepVar.a);
                    return fctx.a;
                }
            };
            list.getClass();
            eaui eauiVar = new eaui();
            eauiVar.c(list);
            fdapVar.invoke(eauiVar);
            eauiVar.c(ekgb.n(((eauj) eauiVar.a()).a));
            defn defnVarI = eavoVar.i(eauiVar.a());
            eawfVar.b = 1;
            objB = febo.b(defnVarI, deepVar, eawfVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        objB.getClass();
        return objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitIsOpen(eavo eavoVar, eatj eatjVar, Long l, fcxy<? super eavn> fcxyVar) throws Exception {
        eawh eawhVar;
        eaul eaulVar;
        if (fcxyVar instanceof eawh) {
            eawhVar = (eawh) fcxyVar;
            int i = eawhVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                eawhVar.b = i - Integer.MIN_VALUE;
            } else {
                eawhVar = new eawh(fcxyVar);
            }
        }
        Object objB = eawhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eawhVar.b;
        if (i2 == 0) {
            fctl.b(objB);
            final deep deepVar = new deep();
            fdap fdapVar = new fdap() { // from class: eawa
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    eavl eavlVar = (eavl) obj;
                    eavlVar.getClass();
                    eavlVar.b(deepVar.a);
                    return fctx.a;
                }
            };
            eatjVar.getClass();
            if (l == null) {
                eaulVar = new eaul();
                eaulVar.a = eatjVar;
                eaulVar.c(System.currentTimeMillis());
            } else {
                long jLongValue = l.longValue();
                eaulVar = new eaul();
                eaulVar.a = eatjVar;
                eaulVar.c(jLongValue);
            }
            fdapVar.invoke(eaulVar);
            defn defnVarK = eavoVar.k(eaulVar.d());
            eawhVar.b = 1;
            objB = febo.b(defnVarK, deepVar, eawhVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        objB.getClass();
        return objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitSearchByText(eavo eavoVar, String str, List<? extends eatg> list, fdap<? super eavq, fctx> fdapVar, fcxy<? super eavt> fcxyVar) throws Exception {
        eawi eawiVar;
        if (fcxyVar instanceof eawi) {
            eawiVar = (eawi) fcxyVar;
            int i = eawiVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                eawiVar.b = i - Integer.MIN_VALUE;
            } else {
                eawiVar = new eawi(fcxyVar);
            }
        }
        Object objB = eawiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eawiVar.b;
        if (i2 == 0) {
            fctl.b(objB);
            deep deepVar = new deep();
            eavq eavqVarS = eavr.s(str, list);
            ((eauo) eavqVarS).a = deepVar.a;
            fdapVar.invoke(eavqVarS);
            defn defnVarF = eavoVar.f(eavqVarS.f(), 3);
            eawiVar.b = 1;
            objB = febo.b(defnVarF, deepVar, eawiVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        objB.getClass();
        return objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitSearchNearby(eavo eavoVar, eask easkVar, List<? extends eatg> list, fdap<? super eavu, fctx> fdapVar, fcxy<? super eavx> fcxyVar) throws Exception {
        eawj eawjVar;
        eask easkVar2;
        List list2;
        if (fcxyVar instanceof eawj) {
            eawjVar = (eawj) fcxyVar;
            int i = eawjVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                eawjVar.b = i - Integer.MIN_VALUE;
            } else {
                eawjVar = new eawj(fcxyVar);
            }
        }
        Object objB = eawjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eawjVar.b;
        if (i2 == 0) {
            fctl.b(objB);
            deep deepVar = new deep();
            eaus eausVar = new eaus();
            if (easkVar == null) {
                throw new NullPointerException("Null locationRestriction");
            }
            eausVar.e = easkVar;
            eausVar.a(list);
            eausVar.h = (byte) 1;
            eausVar.g = deepVar.a;
            fdapVar.invoke(eausVar);
            List list3 = eausVar.f;
            if (list3 == null) {
                throw new IllegalStateException("Property \"placeFields\" has not been set");
            }
            eask easkVar3 = eausVar.e;
            if (easkVar3 == null) {
                throw new IllegalStateException("Property \"locationRestriction\" has not been set");
            }
            List list4 = eausVar.a;
            List list5 = eausVar.b;
            List list6 = eausVar.c;
            List list7 = eausVar.d;
            ejwl.b(easkVar3 instanceof earv, "LocationRestriction must be of type CircularBounds.");
            eausVar.a(ekgb.n(list3));
            if (list4 != null) {
                eausVar.a = ekgb.n(list4);
            }
            if (list5 != null) {
                eausVar.b = ekgb.n(list5);
            }
            if (list6 != null) {
                eausVar.c = ekgb.n(list6);
            }
            if (list7 != null) {
                eausVar.d = ekgb.n(list7);
            }
            if (eausVar.h != 1 || (easkVar2 = eausVar.e) == null || (list2 = eausVar.f) == null) {
                StringBuilder sb = new StringBuilder();
                if (eausVar.e == null) {
                    sb.append(" locationRestriction");
                }
                if (eausVar.f == null) {
                    sb.append(" placeFields");
                }
                if (eausVar.h == 0) {
                    sb.append(" routingSummariesIncluded");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
            }
            defn defnVarM = eavoVar.m(new eaut(eausVar.a, eausVar.b, eausVar.c, eausVar.d, easkVar2, list2, eausVar.g));
            eawjVar.b = 1;
            objB = febo.b(defnVarM, deepVar, eawjVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        objB.getClass();
        return objB;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitIsOpen(eavo eavoVar, String str, Long l, fcxy<? super eavn> fcxyVar) throws Exception {
        eawg eawgVar;
        eaul eaulVar;
        if (fcxyVar instanceof eawg) {
            eawgVar = (eawg) fcxyVar;
            int i = eawgVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                eawgVar.b = i - Integer.MIN_VALUE;
            } else {
                eawgVar = new eawg(fcxyVar);
            }
        }
        Object objB = eawgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eawgVar.b;
        if (i2 == 0) {
            fctl.b(objB);
            final deep deepVar = new deep();
            fdap fdapVar = new fdap() { // from class: eavz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    eavl eavlVar = (eavl) obj;
                    eavlVar.getClass();
                    eavlVar.b(deepVar.a);
                    return fctx.a;
                }
            };
            str.getClass();
            if (l == null) {
                eaulVar = new eaul();
                eaulVar.b = str;
                eaulVar.c(System.currentTimeMillis());
            } else {
                long jLongValue = l.longValue();
                eaulVar = new eaul();
                eaulVar.b = str;
                eaulVar.c(jLongValue);
            }
            fdapVar.invoke(eaulVar);
            defn defnVarK = eavoVar.k(eaulVar.d());
            eawgVar.b = 1;
            objB = febo.b(defnVarK, deepVar, eawgVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        objB.getClass();
        return objB;
    }
}
