package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckws implements bayb {
    private ckxk a;
    private final ckxl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckws(ckxl ckxlVar) {
        this.b = ckxlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ckxk a(MessageCoreData messageCoreData) {
        if (this.a == null) {
            ckxl ckxlVar = this.b;
            String strAs = messageCoreData.as();
            eyga eygaVarAc = messageCoreData.ac();
            ConversationIdType conversationIdTypeA = messageCoreData.A();
            ckvy ckvyVar = (ckvy) ckxlVar.a.b();
            ckvyVar.getClass();
            ckxj ckxjVar = (ckxj) ckxlVar.b.b();
            ckxjVar.getClass();
            cklf cklfVar = (cklf) ckxlVar.c.b();
            cklfVar.getClass();
            cklg cklgVar = (cklg) ckxlVar.d.b();
            cklgVar.getClass();
            arxn arxnVar = (arxn) ckxlVar.k.b();
            arxnVar.getClass();
            arxp arxpVar = (arxp) ckxlVar.l.b();
            arxpVar.getClass();
            arxq arxqVar = (arxq) ckxlVar.m.b();
            arxqVar.getClass();
            conversationIdTypeA.getClass();
            this.a = new ckxr(ckvyVar, ckxjVar, cklfVar, cklgVar, ckxlVar.e, ckxlVar.f, ckxlVar.g, ckxlVar.h, ckxlVar.i, ckxlVar.j, arxnVar, arxpVar, arxqVar, ckxlVar.n, strAs, eygaVarAc, conversationIdTypeA);
        }
        ckxk ckxkVar = this.a;
        if (ckxkVar != null) {
            return ckxkVar;
        }
        fdbq.c("reactionsRcsReceiver");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayb
    public final void d(MessageCoreData messageCoreData) {
        emqr emqrVarB;
        ekgb ekgbVarR;
        engg enggVarB;
        messageCoreData.getClass();
        ckxk ckxkVarA = a(messageCoreData);
        if (ckxkVarA.b()) {
            ConversationIdType conversationIdTypeA = messageCoreData.A();
            String strAB = messageCoreData.aB();
            MessageIdType messageIdTypeC = messageCoreData.C();
            basd basdVarF = messageCoreData.F();
            conversationIdTypeA.getClass();
            strAB.getClass();
            ckxr ckxrVar = (ckxr) ckxkVarA;
            ejyb.c(ckxrVar.b(), "This should be called only if isReaction() is true.", new Object[0]);
            if (!ckxrVar.g.a() || ckxrVar.i()) {
                MessageIdType messageIdTypeC2 = ckxrVar.c();
                eksl ekslVar = (eksl) ckxr.a.h();
                ekslVar.X(cqnc.s, conversationIdTypeA);
                ekslVar.X(cqnc.p, strAB);
                ekslVar.X(ckmz.e, ckxrVar.e());
                ekslVar.X(ckmz.d, messageIdTypeC2);
                ekslVar.X(ckmz.a, messageIdTypeC);
                ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/reactions/transport/rcsfallback/receiver/ReactionsRcsReceiverImpl", "persistInDatabase", BasePaymentResult.ERROR_REQUEST_TIMEOUT, "ReactionsRcsReceiverImpl.java")).q("Trigger persisting of an incoming reaction in the database.");
                ckmh ckmhVar = (ckmh) ckmi.a.createBuilder();
                cklx cklxVar = (cklx) ckly.a.createBuilder();
                cklxVar.copyOnWrite();
                ((ckly) cklxVar.instance).b = strAB;
                ckmhVar.copyOnWrite();
                ckmi ckmiVar = (ckmi) ckmhVar.instance;
                ckly cklyVar = (ckly) cklxVar.build();
                cklyVar.getClass();
                ckmiVar.c = cklyVar;
                ckmiVar.b |= 1;
                if (ckxrVar.f.a()) {
                    String strF = basdVarF.f();
                    if (!strF.isEmpty()) {
                        ckmhVar.copyOnWrite();
                        ckmi ckmiVar2 = (ckmi) ckmhVar.instance;
                        ckmiVar2.b |= 8;
                        ckmiVar2.f = strF;
                    }
                }
                ckxrVar.b.a(ckwk.a(conversationIdTypeA, messageIdTypeC2, ckxrVar.f(), (ckmi) ckmhVar.build(), ckxrVar.g(), null), messageIdTypeC);
            } else {
                eksl ekslVar2 = (eksl) ckxr.a.h();
                ekslVar2.X(cqnc.s, conversationIdTypeA);
                ekslVar2.X(cqnc.p, strAB);
                ekslVar2.X(ckmz.g, ckxrVar.g());
                ekslVar2.X(ckmz.e, ckxrVar.e());
                ekslVar2.X(ckmz.d, ckxrVar.l);
                ekslVar2.X(ckmz.a, messageIdTypeC);
                ekrz ekrzVar = ckmz.h;
                ckml ckmlVarB = ckml.b(ckxrVar.f().e);
                if (ckmlVarB == null) {
                    ckmlVarB = ckml.UNRECOGNIZED;
                }
                ekslVar2.X(ekrzVar, Boolean.valueOf(ckmlVarB == ckml.REACTION_TYPE_UNSPECIFIED));
                ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/reactions/transport/rcsfallback/receiver/ReactionsRcsReceiverImpl", "persistInDatabase", 189, "ReactionsRcsReceiverImpl.java")).q("Dropping RCS reaction due to missing attributes.");
            }
        }
        ckxr ckxrVar2 = (ckxr) ckxkVarA;
        if (ckxrVar2.j()) {
            Optional optionalA = civb.a(ckxrVar2.j, civa.REACTIONS_NAMESPACE, "Origin-Surface-Type");
            if (optionalA.isPresent()) {
                try {
                    emqrVarB = emqr.b(Integer.parseInt((String) optionalA.get()));
                } catch (NumberFormatException e) {
                    ((eksl) ((eksl) ((eksl) ckxr.a.j()).g(e)).h("com/google/android/apps/messaging/shared/reactions/transport/rcsfallback/receiver/ReactionsRcsReceiverImpl", "getReactionOriginSurface", (char) 541, "ReactionsRcsReceiverImpl.java")).q("Failed to parse reaction origin surface.");
                }
            } else {
                emqrVarB = emqr.REACTION_SURFACE_TYPE_UNSPECIFIED;
            }
            emoo emooVar = (emoo) emop.a.createBuilder();
            emqn emqnVar = (emqn) emqo.a.createBuilder();
            int iA = cklf.a(messageCoreData.as());
            emqnVar.copyOnWrite();
            emqo emqoVar = (emqo) emqnVar.instance;
            emqoVar.b |= 1;
            emqoVar.c = iA;
            emqo emqoVar2 = (emqo) emqnVar.build();
            emooVar.copyOnWrite();
            emop emopVar = (emop) emooVar.instance;
            emqoVar2.getClass();
            emopVar.f = emqoVar2;
            emopVar.e = 209;
            if (emqrVarB != null && emqrVarB != emqr.REACTION_SURFACE_TYPE_UNSPECIFIED) {
                emqp emqpVar = (emqp) emqs.a.createBuilder();
                emqpVar.copyOnWrite();
                emqs emqsVar = (emqs) emqpVar.instance;
                emqsVar.c = emqrVarB.k;
                emqsVar.b |= 1;
                emooVar.copyOnWrite();
                emop emopVar2 = (emop) emooVar.instance;
                emqs emqsVar2 = (emqs) emqpVar.build();
                emqsVar2.getClass();
                emopVar2.d = emqsVar2;
                emopVar2.c = 103;
            }
            ckml ckmlVarB2 = ckml.b(ckxrVar2.f().e);
            if (ckmlVarB2 == null) {
                ckmlVarB2 = ckml.UNRECOGNIZED;
            }
            if (ckmlVarB2 == ckml.REACTION_TYPE_UNSPECIFIED) {
                int i = ekgb.d;
                ekgbVarR = ekoe.a;
            } else {
                ekgbVarR = ekgb.r((emop) emooVar.build());
            }
            if (ckxrVar2.h().booleanValue()) {
                ckmc ckmcVarG = ckxrVar2.g();
                boolean z = !ckxrVar2.c().c();
                ckml ckmlVarB3 = ckml.b(ckxrVar2.f().e);
                if (ckmlVarB3 == null) {
                    ckmlVarB3 = ckml.UNRECOGNIZED;
                }
                enggVarB = cklf.c(ckmcVarG, z, ckmlVarB3 == ckml.CUSTOM, cklf.f(ckxrVar2.f(), ckxrVar2.j));
            } else {
                ckmc ckmcVarG2 = ckxrVar2.g();
                boolean z2 = !ckxrVar2.c().c();
                ckml ckmlVarB4 = ckml.b(ckxrVar2.f().e);
                if (ckmlVarB4 == null) {
                    ckmlVarB4 = ckml.UNRECOGNIZED;
                }
                enggVarB = cklf.b(ckmcVarG2, z2, ckmlVarB4 == ckml.CUSTOM, cklf.e(ckxrVar2.f(), ckxrVar2.j, messageCoreData.F()));
            }
            ckxrVar2.c.g(messageCoreData, ekgbVarR, enggVarB);
            ckxrVar2.d.b(ckxrVar2.f(), ckxrVar2.g(), !ckxrVar2.c().c());
            if (ckxrVar2.h.a() && ckxrVar2.c().c() && ckxrVar2.e().k()) {
                ailn ailnVarA = ((aimb) ckxrVar2.i.b()).a();
                ellg ellgVar = (ellg) ellh.a.createBuilder();
                ellf ellfVar = ellf.MISSING_RCS_MESSAGE_EVENT;
                ellgVar.copyOnWrite();
                ellh ellhVar = (ellh) ellgVar.instance;
                ellhVar.j = ellfVar.f11do;
                ellhVar.b |= 1;
                enur enurVar = (enur) enut.a.createBuilder();
                enurVar.copyOnWrite();
                enut enutVar = (enut) enurVar.instance;
                enutVar.c = 3;
                enutVar.b = 1 | enutVar.b;
                String strF2 = ckxrVar2.e().f();
                enurVar.copyOnWrite();
                enut enutVar2 = (enut) enurVar.instance;
                enutVar2.b |= 2;
                enutVar2.d = strF2;
                ellgVar.copyOnWrite();
                ellh ellhVar2 = (ellh) ellgVar.instance;
                enut enutVar3 = (enut) enurVar.build();
                enutVar3.getClass();
                ellhVar2.cA = enutVar3;
                ellhVar2.i |= 128;
                ailnVarA.j(ellgVar, aioj.LOG_SPEC_MISSING_RCS_MESSAGE_DEBUG_EVENT);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    @Override // defpackage.bayb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(MessageCoreData messageCoreData) {
        messageCoreData.getClass();
        ckxk ckxkVarA = a(messageCoreData);
        boolean z = false;
        messageCoreData.bx(messageCoreData.cF() || ckxkVarA.b());
        if (!messageCoreData.cM()) {
            final ckxr ckxrVar = (ckxr) ckxkVarA;
            if (ckxrVar.b()) {
                if ((!ckxrVar.g.a() || ckxrVar.i()) && !ckxrVar.c().c()) {
                    brdr brdrVarD = MessagesTable.d();
                    brdrVarD.A("shouldNotify");
                    brdrVarD.c(MessagesTable.c.k);
                    brdrVarD.h(new Function() { // from class: ckxm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            brec brecVar = (brec) obj;
                            brecVar.p(ckxrVar.c());
                            brecVar.A(false);
                            return brecVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    brap brapVar = (brap) brdrVarD.b().p();
                    try {
                        if (brapVar.moveToFirst()) {
                            boolean zP = baui.p(brapVar.i());
                            brapVar.close();
                            if (!zP) {
                            }
                        } else {
                            brapVar.close();
                        }
                        z = true;
                    } catch (Throwable th) {
                        try {
                            brapVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else {
                    z = true;
                }
            }
        }
        messageCoreData.bz(z);
        if (ckxkVarA.a() != null) {
            for (MessagePartCoreData messagePartCoreData : messageCoreData.M()) {
                if (messagePartCoreData.bv()) {
                    messagePartCoreData.aI(ckxkVarA.a());
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayb
    public final /* synthetic */ void k(MessageCoreData messageCoreData) {
        messageCoreData.getClass();
    }

    @Override // defpackage.bayb
    public final /* synthetic */ void g(MessageCoreData messageCoreData) {
    }
}
