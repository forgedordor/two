package com.google.android.apps.messaging.util.examplestore;

import android.content.Context;
import android.text.TextUtils;
import defpackage.cdej;
import defpackage.cogw;
import defpackage.cqbd;
import defpackage.craw;
import defpackage.crbb;
import defpackage.daml;
import defpackage.damw;
import defpackage.damx;
import defpackage.damy;
import defpackage.danm;
import defpackage.dann;
import defpackage.ddix;
import defpackage.ddkc;
import defpackage.eieh;
import defpackage.eigp;
import defpackage.eosc;
import defpackage.evqe;
import defpackage.evrr;
import defpackage.evsn;
import defpackage.evtj;
import defpackage.eygg;
import defpackage.faez;
import defpackage.fcsu;
import defpackage.fdap;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class MessagesExampleStoreService extends damx {
    public damy a;
    public eigp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ab  */
    /* JADX WARN: Type inference failed for: r20v0, types: [eygg, java.lang.Object] */
    @Override // defpackage.ddjb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(String str, byte[] bArr, byte[] bArr2, ddkc ddkcVar) {
        ddix damlVar;
        eieh eiehVarC = this.b.c("MessagesExampleStoreService::startQuery", "com/google/android/apps/messaging/util/examplestore/MessagesExampleStoreService", "startQuery", 28);
        try {
            damy damyVar = this.a;
            cqbd cqbdVarA = damy.a.a();
            cqbdVarA.I("startQuery called");
            cqbdVarA.A("collection", str);
            cqbdVarA.r();
            Optional optional = damyVar.b;
            if (!optional.isPresent()) {
                try {
                    evqe evqeVar = (evqe) evsn.parseFrom(evqe.a, bArr);
                    try {
                        final int i = 0;
                        if (!evqeVar.b.isEmpty() && !"type.googleapis.com/google3.knowledge.hobbes.chat.brella.SelectionCriteria".equals(evqeVar.b)) {
                            throw new evtj(String.format("Incorrect type url: %s, expected: %s", evqeVar.b, "type.googleapis.com/google3.knowledge.hobbes.chat.brella.SelectionCriteria"));
                        }
                        faez faezVar = (faez) evsn.parseFrom(faez.a, evqeVar.c, evrr.a());
                        if (TextUtils.equals(str, "/hobbes-chat-bugle-collection")) {
                            Optional optional2 = damyVar.b;
                            if (optional2.isEmpty()) {
                                damy.a.r("P2pConversationTrainingUtils not available, will not provide training examples.");
                                i = 5;
                            } else if (!((craw) ((eygg) optional2.get()).b()).g()) {
                                damy.a.r("Training flag is not enabled, will not provide training examples.");
                                i = 2;
                            } else if (!((craw) ((eygg) optional2.get()).b()).h()) {
                                damy.a.r("Training setting is not enabled, will not provide training examples.");
                                i = 4;
                            }
                        } else {
                            cqbd cqbdVarE = damy.a.e();
                            cqbdVarE.I("Unrecognized collection, will not provide training examples.");
                            cqbdVarE.A("collection", str);
                            cqbdVarE.r();
                            i = 6;
                        }
                        if (i == 0) {
                            ((damw) damyVar.c.b()).b(new fdap() { // from class: damr
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj) {
                                    elgs elgsVar = (elgs) obj;
                                    int i2 = damw.a;
                                    elgsVar.getClass();
                                    elyz elyzVar = (elyz) elzb.a.createBuilder();
                                    elyzVar.getClass();
                                    elgsVar.a(emlm.a(elyzVar));
                                    return fctx.a;
                                }
                            });
                            dann dannVar = damyVar.d;
                            Context context = (Context) dannVar.a.b();
                            context.getClass();
                            fcsu fcsuVar = dannVar.b;
                            fcsu fcsuVar2 = dannVar.c;
                            fcsu fcsuVar3 = dannVar.d;
                            fcsu fcsuVar4 = dannVar.e;
                            eosc eoscVar = (eosc) dannVar.f.b();
                            eoscVar.getClass();
                            eosc eoscVar2 = (eosc) dannVar.g.b();
                            eoscVar2.getClass();
                            ?? B = dannVar.h.b();
                            B.getClass();
                            cogw cogwVar = (cogw) dannVar.i.b();
                            cogwVar.getClass();
                            crbb crbbVar = (crbb) dannVar.j.b();
                            crbbVar.getClass();
                            fcsu fcsuVar5 = dannVar.k;
                            eigp eigpVar = (eigp) dannVar.l.b();
                            eigpVar.getClass();
                            faezVar.getClass();
                            damlVar = new danm(context, fcsuVar, fcsuVar2, fcsuVar3, fcsuVar4, eoscVar, eoscVar2, B, cogwVar, crbbVar, fcsuVar5, eigpVar, faezVar);
                        } else {
                            ((damw) damyVar.c.b()).b(new fdap() { // from class: damt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj) {
                                    elgs elgsVar = (elgs) obj;
                                    int i2 = damw.a;
                                    elgsVar.getClass();
                                    elyz elyzVar = (elyz) elzb.a.createBuilder();
                                    elyzVar.getClass();
                                    elyzVar.copyOnWrite();
                                    elzb elzbVar = (elzb) elyzVar.instance;
                                    elzbVar.c = i - 1;
                                    elzbVar.b |= 1;
                                    elgsVar.a(emlm.a(elyzVar));
                                    return fctx.a;
                                }
                            });
                            damlVar = new daml();
                        }
                        ddkcVar.b(damlVar);
                    } catch (evtj e) {
                        String strConcat = "Error parsing SelectionCriteria proto: ".concat(String.valueOf(e.getMessage()));
                        cqbd cqbdVarE2 = damy.a.e();
                        cqbdVarE2.I(strConcat);
                        cqbdVarE2.s(e);
                        ddkcVar.a(10, strConcat);
                    }
                } catch (evtj e2) {
                    cqbd cqbdVarE3 = damy.a.e();
                    cqbdVarE3.I("Error parsing Any proto from criteria");
                    cqbdVarE3.s(e2);
                    ddkcVar.a(10, "Error parsing Any proto from criteria");
                }
            } else if (str.equals("/bugle_p2p_suggestion_fa_collection")) {
                ddkcVar.b((((Boolean) cdej.a.e()).booleanValue() && ((craw) ((eygg) optional.get()).b()).h()) ? (ddix) damyVar.e.b() : new daml());
            } else if (str.equals("/bugle_p2p_suggestion_text_collection")) {
                ddkcVar.b((((Boolean) cdej.b.e()).booleanValue() && ((craw) ((eygg) damyVar.b.get()).b()).h()) ? (ddix) damyVar.f.b() : new daml());
            }
            eiehVarC.close();
        } finally {
        }
    }
}
