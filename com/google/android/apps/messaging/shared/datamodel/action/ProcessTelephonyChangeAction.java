package com.google.android.apps.messaging.shared.datamodel.action;

import android.content.ContentUris;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Telephony;
import com.google.android.apps.messaging.shared.datamodel.action.ProcessTelephonyChangeAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.action.common.ThrottledAction;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import defpackage.aipo;
import defpackage.axyq;
import defpackage.axyr;
import defpackage.aymo;
import defpackage.ayqd;
import defpackage.baxe;
import defpackage.brdu;
import defpackage.bxlc;
import defpackage.cczi;
import defpackage.cdag;
import defpackage.cgfy;
import defpackage.cggb;
import defpackage.cggc;
import defpackage.cmnu;
import defpackage.cmny;
import defpackage.cmoc;
import defpackage.cmof;
import defpackage.cmqf;
import defpackage.cmqj;
import defpackage.cmvy;
import defpackage.cogw;
import defpackage.cqbd;
import defpackage.cqce;
import defpackage.crny;
import defpackage.ekpg;
import defpackage.elgm;
import defpackage.enqq;
import defpackage.fcsu;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ProcessTelephonyChangeAction extends ThrottledAction implements Parcelable {
    public static final Parcelable.Creator<Action<Void>> CREATOR;
    private static final UriMatcher d;
    private final fcsu e;
    private final fcsu f;
    private final crny g;
    private final cggc h;
    private final bxlc i;
    private final fcsu j;
    private final fcsu k;
    private static final cqce c = cqce.g("BugleDataModel", "ProcessTelephonyChangeAction");
    static final cczi a = cdag.e(cdag.b, "process_telephony_change_full_sync_threshold", 5);
    static final cczi b = cdag.f(cdag.b, "process_telephony_change_spot_sync_age_limit_during_full_sync_millis", 3600000);

    /* compiled from: PG */
    public interface a {
        axyr ia();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        d = uriMatcher;
        uriMatcher.addURI("sms", "#", 0);
        uriMatcher.addURI("sms", "inbox/#", 1);
        uriMatcher.addURI("sms", "sent/#", 2);
        uriMatcher.addURI("sms", "outbox/#", 3);
        uriMatcher.addURI("sms", "failed/#", 4);
        uriMatcher.addURI("mms", "#", 10);
        uriMatcher.addURI("mms", "inbox/#", 11);
        uriMatcher.addURI("mms", "sent/#", 12);
        uriMatcher.addURI("mms", "outbox/#", 13);
        CREATOR = new axyq();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ProcessTelephonyChangeAction(Context context, fcsu<baxe> fcsuVar, fcsu<cmqf> fcsuVar2, crny crnyVar, aipo aipoVar, ayqd ayqdVar, cggc cggcVar, bxlc bxlcVar, cmof cmofVar, fcsu<cmqj> fcsuVar3, fcsu<cogw> fcsuVar4, Uri uri) {
        super(elgm.PROCESS_TELEPHONY_CHANGE_ACTION);
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = crnyVar;
        this.h = cggcVar;
        this.i = bxlcVar;
        this.j = fcsuVar3;
        this.k = fcsuVar4;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(uri);
        this.v.u("uri_list", arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Uri l(Uri uri) {
        if (uri == null) {
            return null;
        }
        int iMatch = d.match(uri);
        if (iMatch == 0) {
            return uri;
        }
        if (iMatch == 1 || iMatch == 2 || iMatch == 3 || iMatch == 4) {
            return m(Telephony.Sms.CONTENT_URI, uri);
        }
        switch (iMatch) {
            case 10:
                return uri;
            case 11:
            case 12:
            case 13:
                return m(Telephony.Mms.CONTENT_URI, uri);
            default:
                return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Uri m(Uri uri, Uri uri2) {
        try {
            return Uri.withAppendedPath(uri, Long.toString(ContentUris.parseId(uri2)));
        } catch (NumberFormatException | UnsupportedOperationException unused) {
            cqbd cqbdVarB = c.b();
            cqbdVarB.I("invalid uri");
            cqbdVarB.I(uri2);
            cqbdVarB.I("for");
            cqbdVarB.I(uri);
            cqbdVarB.r();
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean n(MessageCoreData messageCoreData) {
        return messageCoreData != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final String c() {
        return "Bugle.DataModel.Action.ProcessTelephonyChange.ExecuteAction.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.ThrottledAction
    public final int f() {
        return 116;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.ThrottledAction
    public final long g() {
        return 10L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.ThrottledAction
    public final String h() {
        return "ProcessTelephonyChangeAction";
    }

    /* JADX DEBUG: Class process forced to load method for inline: cggb.a(cggb):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02b1  */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.ThrottledAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        boolean z;
        int iB;
        crny crnyVar = this.g;
        ArrayList arrayListM = this.v.m("uri_list");
        int iC = crnyVar.c();
        Optional optionalOf = arrayListM.size() > ((Integer) a.e()).intValue() ? Optional.of(enqq.TELEPHONY_CHANGE_TOO_MANY_CHANGES) : Collection.EL.stream(arrayListM).anyMatch(new Predicate() { // from class: axyp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            /* renamed from: negate */
            public final /* synthetic */ Predicate mo538negate() {
                return Predicate$CC.$default$negate(this);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ProcessTelephonyChangeAction.l((Uri) obj) == null;
            }
        }) ? Optional.of(enqq.TELEPHONY_CHANGE_NULL_URI) : Optional.empty();
        if (optionalOf.isPresent()) {
            fcsu fcsuVar = this.f;
            if (((cmqf) fcsuVar.b()).u()) {
                c.p("Found sync already running, not requesting a new sync.");
                return;
            } else {
                ((cmqf) fcsuVar.b()).k((enqq) optionalOf.get());
                return;
            }
        }
        int size = arrayListM.size();
        for (int i = 0; i < size; i++) {
            Uri uri = (Uri) arrayListM.get(i);
            cqce cqceVar = c;
            cqbd cqbdVarC = cqceVar.c();
            cqbdVarC.I("external telephony provider change ");
            cqbdVarC.I(uri);
            cqbdVarC.r();
            Uri uriL = l(uri);
            if (uriL == null) {
                cqceVar.p("not single message change, force full sync");
                ((cmqf) this.f.b()).k(enqq.TELEPHONY_CHANGE);
            } else {
                cmnu cmnuVarS = ((cmqj) this.j.b()).s(uriL, iC);
                fcsu fcsuVar2 = this.e;
                MessageCoreData messageCoreDataZ = ((baxe) fcsuVar2.b()).z(uriL);
                if (cmnuVarS == null) {
                    z = false;
                    if (z || n(messageCoreDataZ)) {
                        if (z && n(messageCoreDataZ)) {
                            cqbd cqbdVarC2 = cqceVar.c();
                            cqbdVarC2.I("sync deleted message.");
                            cqbdVarC2.I(uri);
                            cqbdVarC2.r();
                            ((cmqf) this.f.b()).m(uri, Instant.ofEpochMilli(messageCoreDataZ.o()));
                        } else if (z || !n(messageCoreDataZ)) {
                            cqceVar.r("changed message not found anywhere");
                        } else {
                            String[] strArr = MessagesTable.a;
                            brdu brduVar = new brdu();
                            brduVar.ap("ProcessTelephonyChangeAction#executeAction");
                            int iB2 = cmnuVarS.b();
                            if (cmnuVarS.a() != 0) {
                                cmny cmnyVar = (cmny) cmnuVarS;
                                iB = cmvy.a(cmnyVar.k(), cmnyVar.j(), iB2);
                            } else {
                                int i2 = ((cmoc) cmnuVarS).h;
                                iB = cmvy.b(i2 != 1, i2, iB2);
                            }
                            if (iB != messageCoreDataZ.k()) {
                                brduVar.U(iB);
                                brduVar.B(cmnuVarS.b());
                            }
                            boolean z2 = cmnuVarS.a() != 0 ? ((cmny) cmnuVarS).m : ((cmoc) cmnuVarS).l;
                            if (z2 != messageCoreDataZ.cM()) {
                                brduVar.v(z2);
                            }
                            boolean z3 = cmnuVarS.a() != 0 ? ((cmny) cmnuVarS).l : ((cmoc) cmnuVarS).k;
                            if (z3 != messageCoreDataZ.cN()) {
                                brduVar.F(z3);
                            }
                            if (!brduVar.b().o()) {
                                cqbd cqbdVarC3 = cqceVar.c();
                                cqbdVarC3.I("update message");
                                cqbdVarC3.I(cmnuVarS.d());
                                cqbdVarC3.I("with");
                                cqbdVarC3.I(brduVar);
                                cqbdVarC3.r();
                                if (((baxe) fcsuVar2.b()).V(messageCoreDataZ.A(), messageCoreDataZ.C(), brduVar)) {
                                    this.i.c();
                                    cggc cggcVar = this.h;
                                    cgfy cgfyVar = (cgfy) cggb.a.createBuilder();
                                    cgfyVar.copyOnWrite();
                                    cggb.a((cggb) cgfyVar.instance);
                                    cggcVar.d((cggb) cgfyVar.build());
                                } else {
                                    cqbd cqbdVarE = cqceVar.e();
                                    cqbdVarE.I("failed to update message.");
                                    cqbdVarE.I(cmnuVarS.d());
                                    cqbdVarE.r();
                                }
                            }
                        }
                    } else if (((Boolean) ((cczi) cmqf.a.get()).e()).booleanValue()) {
                        long millis = Duration.between(Instant.ofEpochMilli(cmnuVarS.c()), ((cogw) this.k.b()).f()).toMillis();
                        cczi ccziVar = b;
                        if (millis <= ((Long) ccziVar.e()).longValue() || !((cmqf) this.f.b()).u()) {
                            cqbd cqbdVarC4 = cqceVar.c();
                            cqbdVarC4.I("Message exists in Telephony but not in Bugle. Requesting Spot Sync.");
                            cqbdVarC4.A("message uri", uri);
                            cqbdVarC4.r();
                            ((cmqf) this.f.b()).m(uri, Instant.ofEpochMilli(cmnuVarS.c()));
                        } else {
                            cqbd cqbdVarC5 = cqceVar.c();
                            cqbdVarC5.I("Message is older than age limit while full sync in progress");
                            cqbdVarC5.A("message uri", uri);
                            cqbdVarC5.A("spotSyncAgeLimitDuringFullSyncMillis", ccziVar.e());
                            cqbdVarC5.r();
                        }
                    } else {
                        cqbd cqbdVarC6 = cqceVar.c();
                        cqbdVarC6.I("sync new message.");
                        cqbdVarC6.I(uri);
                        cqbdVarC6.r();
                        ((cmqf) this.f.b()).m(uri, Instant.ofEpochMilli(cmnuVarS.c()));
                    }
                } else {
                    if ((cmnuVarS.a() != 0 ? ((cmny) cmnuVarS).i : ((cmoc) cmnuVarS).i) >= 0) {
                        z = true;
                    }
                    if (z) {
                        if (z) {
                            if (z) {
                                cqceVar.r("changed message not found anywhere");
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.ThrottledAction
    public final void j(ThrottledAction throttledAction) {
        aymo aymoVar = this.v;
        ArrayList arrayListM = throttledAction.v.m("uri_list");
        ArrayList arrayListM2 = aymoVar.m("uri_list");
        HashSet hashSetG = ekpg.g(arrayListM.size() + arrayListM2.size());
        hashSetG.addAll(arrayListM);
        hashSetG.addAll(arrayListM2);
        ArrayList arrayList = new ArrayList(hashSetG.size());
        arrayList.addAll(hashSetG);
        aymoVar.u("uri_list", arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.ThrottledAction, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C(parcel, i);
    }

    public ProcessTelephonyChangeAction(fcsu fcsuVar, fcsu fcsuVar2, crny crnyVar, cggc cggcVar, bxlc bxlcVar, fcsu fcsuVar3, fcsu fcsuVar4, Parcel parcel) {
        super(parcel, elgm.PROCESS_TELEPHONY_CHANGE_ACTION);
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = crnyVar;
        this.h = cggcVar;
        this.i = bxlcVar;
        this.j = fcsuVar3;
        this.k = fcsuVar4;
    }
}
