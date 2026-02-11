package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.ims.rcsservice.chatsession.ChatSessionMessageEvent;
import com.google.android.ims.rcsservice.chatsession.message.ChatMessage;
import com.google.android.rcs.client.messaging.data.AutoValue_FileTransferInformation;
import com.google.android.rcs.client.messaging.data.ContentType;
import com.google.android.rcs.client.messaging.data.FileInformation;
import com.google.android.rcs.client.messaging.data.FileTransferInformation;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.communication.synapse.security.scytale.HandleReceiptResult;
import com.google.communication.synapse.security.scytale.NativeMessageEncryptorV2;
import com.google.communication.synapse.security.scytale.Scope;
import com.google.communication.synapse.security.scytale.SecureMessage;
import com.google.communication.synapse.security.scytale.SecureMessageType;
import com.google.communication.synapse.security.scytale.UserDevice;
import com.google.media.webrtc.common.StatusOr;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Callable;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwip {
    public static final cqce a = cqce.g("BugleE2eeEtouffee", "IncomingEncryptedMessageProcessor");
    public final fcsu b;
    public final bwln c;
    public final atal d;
    public final bwet e;
    public final atzx f;
    public final bwiq g;
    public final bwmz h;
    public final ains i;
    public final eosc j;
    public final eosc k;
    public final bwkc l;
    public final atak m;
    public final bwey n;
    public final fcsu o;
    public final fcsu p;
    public final aqtx q;
    private final cogw r;
    private final fcsu s;
    private final fcsu t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwip(fcsu fcsuVar, bwln bwlnVar, cogw cogwVar, bwet bwetVar, atzx atzxVar, bwiq bwiqVar, bwmz bwmzVar, ains ainsVar, eosc eoscVar, eosc eoscVar2, bwkc bwkcVar, atak atakVar, bwey bweyVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, aqtx aqtxVar, fcsu fcsuVar6) {
        this.b = fcsuVar;
        this.c = bwlnVar;
        this.r = cogwVar;
        this.e = bwetVar;
        this.f = atzxVar;
        this.g = bwiqVar;
        this.h = bwmzVar;
        this.l = bwkcVar;
        this.m = atakVar;
        this.n = bweyVar;
        this.o = fcsuVar2;
        this.p = fcsuVar5;
        this.q = aqtxVar;
        ContentType contentType = efnf.a;
        ContentType contentType2 = efnk.a;
        this.s = fcsuVar3;
        this.i = ainsVar;
        this.k = eoscVar2;
        this.j = eoscVar;
        this.d = new atal();
        this.t = fcsuVar6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Bundle a(Optional optional, elpg elpgVar) {
        Bundle bundle = new Bundle();
        bundle.putString("chat.extra.wrappingContentType", dfqb.c);
        if (optional.isPresent()) {
            bundle.putString("chat.extra.customDeliveryReceiptContentType", ((ChatMessage) optional.get()).getContentType());
            bundle.putByteArray("chat.extra.customDeliveryReceipt", ((ChatMessage) optional.get()).getContent());
        }
        bundle.putByteArray("chat.extra.logData", elpgVar.toByteArray());
        return bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiju d(aufh aufhVar) {
        ejwl.m((aufhVar.c & 64) != 0, "Receiver must be set");
        aubq aubqVar = aufhVar.h;
        if (aubqVar == null) {
            aubqVar = aubq.a;
        }
        return eijx.e(aubqVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void g(Exception exc) {
        cqbd cqbdVarE = a.e();
        cqbdVarE.I("No MessageEncryptor available to decrypt incoming message.");
        cqbdVarE.A("errorMessage", exc.getMessage());
        cqbdVarE.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean i(aufh aufhVar) {
        aubq aubqVar = aufhVar.f;
        if (aubqVar == null) {
            aubqVar = aubq.a;
        }
        aubp aubpVarB = aubp.b(aubqVar.c);
        if (aubpVarB == null) {
            aubpVarB = aubp.UNKNOWN_TYPE;
        }
        return aubpVarB.equals(aubp.GROUP);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final chxo b(atys atysVar) {
        if (!atysVar.e().d.r()) {
            throw new IllegalStateException("Unable to parse the incoming content as an encrypted message.");
        }
        aufh aufhVar = ((atuy) atysVar).a;
        aubp aubpVar = aubp.GROUP;
        aubq aubqVar = aufhVar.f;
        if (aubqVar == null) {
            aubqVar = aubq.a;
        }
        aubp aubpVarB = aubp.b(aubqVar.c);
        if (aubpVarB == null) {
            aubpVarB = aubp.UNKNOWN_TYPE;
        }
        boolean zEquals = aubpVar.equals(aubpVarB);
        chxn chxnVarF = chxo.F();
        chug chugVar = (chug) chxnVarF;
        chugVar.a = basd.a(aufhVar.j);
        aubq aubqVar2 = aufhVar.d;
        if (aubqVar2 == null) {
            aubqVar2 = aubq.a;
        }
        chxnVarF.l(aubqVar2.d);
        aubq aubqVar3 = aufhVar.d;
        if (aubqVar3 == null) {
            aubqVar3 = aubq.a;
        }
        chxnVarF.k(aubqVar3);
        chugVar.d = atysVar.e().d.E();
        evvp evvpVar = aufhVar.n;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        chxnVarF.o(evxc.a(evvpVar));
        chxnVarF.j(this.r.f().toEpochMilli());
        atal atalVar = this.d;
        aubx aubxVar = atysVar.e().c;
        if (aubxVar == null) {
            aubxVar = aubx.a;
        }
        chugVar.h = ((ContentType) atalVar.fM(aubxVar)).toString();
        chxnVarF.i();
        chxnVarF.e(zEquals);
        chxnVarF.p(0);
        aubp aubpVar2 = aubp.BOT;
        aubq aubqVar4 = aufhVar.d;
        if (aubqVar4 == null) {
            aubqVar4 = aubq.a;
        }
        aubp aubpVarB2 = aubp.b(aubqVar4.c);
        if (aubpVarB2 == null) {
            aubpVarB2 = aubp.UNKNOWN_TYPE;
        }
        chxnVarF.f(aubpVar2.equals(aubpVarB2));
        eyga eygaVar = aufhVar.l;
        if (eygaVar == null) {
            eygaVar = eyga.a;
        }
        chugVar.i = eygaVar;
        chxnVarF.c(false);
        aubq aubqVar5 = aufhVar.h;
        if (aubqVar5 == null) {
            aubqVar5 = aubq.a;
        }
        chxnVarF.m(aubqVar5);
        chxnVarF.d(false);
        chxnVarF.g(false);
        awky awkyVar = aufhVar.e;
        if (awkyVar == null) {
            awkyVar = awky.a;
        }
        chxnVarF.n(awjj.a(awkyVar));
        if (((arph) this.t.b()).a()) {
            axfx axfxVar = aufhVar.i;
            if (axfxVar == null) {
                axfxVar = axfx.a;
            }
            chugVar.c = awzn.a(axfxVar);
        }
        if (zEquals) {
            awso awsoVar = aufhVar.g;
            if (awsoVar == null) {
                awsoVar = awso.a;
            }
            chugVar.e = awou.a(awsoVar);
        }
        if (bwbv.g() && zEquals) {
            chugVar.f = aufhVar.k;
            aubq aubqVar6 = aufhVar.f;
            if (aubqVar6 == null) {
                aubqVar6 = aubq.a;
            }
            chugVar.g = aubqVar6.d;
        }
        evsz evszVar = new evsz(aufhVar.q, aufh.a);
        chxnVarF.c(evszVar.contains(aufg.POSITIVE_DELIVERY));
        chxnVarF.d(evszVar.contains(aufg.DISPLAY));
        chxnVarF.g(evszVar.contains(aufg.NEGATIVE_DELIVERY));
        return chxnVarF.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju c(final atys atysVar, final evqs evqsVar) {
        final eiju eijuVarD = d(((atuy) atysVar).a);
        eooz eoozVar = new eooz() { // from class: bwih
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return ((bwbn) this.a.b.b()).b((String) obj);
            }
        };
        eosc eoscVar = this.k;
        final eiju eijuVarI = eijuVarD.i(eoozVar, eoscVar);
        return eijuVarI.i(new eooz() { // from class: bwii
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                final NativeMessageEncryptorV2 nativeMessageEncryptorV2 = (NativeMessageEncryptorV2) obj;
                final eyfr eyfrVar = (eyfr) evsn.parseFrom(eyfr.a, evqsVar, evrr.a());
                final atys atysVar2 = atysVar;
                if (bwbv.g() && eyfrVar.e) {
                    cqbd cqbdVarE = bwip.a.e();
                    cqbdVarE.I("Unexpected FTD is received.");
                    cqbdVarE.h(basd.a(((atuy) atysVar2).a.j));
                    cqbdVarE.r();
                    return eijx.e(bwkb.e(bwbw.INVALID_FTD_RECEIPT));
                }
                eiju eijuVar = eijuVarD;
                final bwip bwipVar = this.a;
                String str = (String) eork.q(eijuVar);
                final basd basdVarA = basd.a(((atuy) atysVar2).a.j);
                return bwipVar.c.a(str).i(new eooz() { // from class: bwia
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        bwip bwipVar2 = bwipVar;
                        eyfr eyfrVar2 = eyfrVar;
                        chxo chxoVarB = bwipVar2.b(atysVar2);
                        NativeMessageEncryptorV2 nativeMessageEncryptorV22 = nativeMessageEncryptorV2;
                        bwkb bwkbVarA = bwipVar2.l.a((String) obj2, eyfrVar2, chxoVarB, nativeMessageEncryptorV22);
                        bwipVar2.h(bwkbVarA, basdVarA);
                        return eijx.e(bwkbVarA);
                    }
                }, bwipVar.j);
            }
        }, eoscVar).e(evtj.class, new ejvr() { // from class: bwij
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cqbd cqbdVarE = bwip.a.e();
                cqbdVarE.I("Unable to parse the incoming chat message content as a MessageEnvelope.");
                cqbdVarE.A("errorMessage", ((evtj) obj).getMessage());
                cqbdVarE.r();
                return bwkb.e(bwbw.INVALID_PROTOCOL_BUFFER);
            }
        }, eoscVar).e(IllegalStateException.class, new ejvr() { // from class: bwik
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                bwip.g((IllegalStateException) obj);
                return bwkb.e(bwbw.ENCRYPTOR_NOT_FOUND);
            }
        }, eoscVar).i(new eooz() { // from class: bwil
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return this.a.e(atysVar, (bwkb) obj, eijuVarI);
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju e(final atys atysVar, final bwkb bwkbVar, final eiju eijuVar) {
        return eijx.h(new eooy() { // from class: bwhx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0136  */
            @Override // defpackage.eooy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final ListenableFuture a() {
                eiju eijuVarE;
                bwkb bwkbVar2 = bwkbVar;
                final eyfx eyfxVarB = bwkbVar2.b();
                final Optional optionalOfNullable = Optional.ofNullable(bwkbVar2.a());
                final bwip bwipVar = this.a;
                final atys atysVar2 = atysVar;
                if (eyfxVarB == null) {
                    bwbw bwbwVar = (bwbw) bwkbVar2.c().orElse(optionalOfNullable.isPresent() ? bwbw.FTD : bwbw.EMPTY_ENCRYPTED_ENVELOPE);
                    bwey bweyVar = bwipVar.n;
                    basd basdVarA = basd.a(((atuy) atysVar2).a.j);
                    Optional optionalOf = Optional.of(bwbwVar);
                    if (bweyVar.c.a()) {
                        ((cbqh) bweyVar.b.b()).c(basdVarA, basd.a, 4, 24, elnk.a(((Integer) optionalOf.map(new Function() { // from class: bweu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Integer.valueOf(((bwbw) obj).y + 10);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).orElse(0)).intValue()));
                    } else {
                        bweyVar.f(basdVarA, basd.a, 4, 24, elnk.a(((Integer) optionalOf.map(new Function() { // from class: bwev
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Integer.valueOf(((bwbw) obj).y + 10);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).orElse(0)).intValue()));
                    }
                    bwipVar.i.e("Bugle.Etouffee.DecryptionAborted.Reason", bwbwVar.y);
                    if (!optionalOfNullable.isEmpty()) {
                        return bwipVar.f(atysVar2, optionalOfNullable);
                    }
                    bwip.a.p("No decrypted message and no FTD receipt. Drop the message.");
                    return eijx.e(atav.FAIL_NO_RETRY);
                }
                eiju eijuVar2 = eijuVar;
                final ContentType contentTypeE = ContentType.e(eyfxVarB.c);
                final NativeMessageEncryptorV2 nativeMessageEncryptorV2 = (NativeMessageEncryptorV2) eork.q(eijuVar2);
                if ((bwbv.g() && ((Boolean) bwbv.d.e()).booleanValue()) || bwbv.f()) {
                    final bwmz bwmzVar = bwipVar.h;
                    ContentType contentTypeE2 = ContentType.e(eyfxVarB.c);
                    if (efne.e.g(contentTypeE2) || efne.c.g(contentTypeE2) || efne.b.g(contentTypeE2)) {
                        eyga eygaVar = eyfxVarB.f;
                        if (eygaVar == null) {
                            eygaVar = eyga.a;
                        }
                        if (civb.a(eygaVar, civa.ETOUFFEE_NAMESPACE, "original-message-id").isPresent()) {
                            eijuVarE = eijx.g(new Callable() { // from class: bwmu
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    cqce cqceVar = bwmz.a;
                                    cqceVar.m("Converting a resent message to group message.");
                                    eyga eygaVar2 = eyfxVarB.f;
                                    if (eygaVar2 == null) {
                                        eygaVar2 = eyga.a;
                                    }
                                    atys atysVar3 = atysVar2;
                                    bwmz bwmzVar2 = bwmzVar;
                                    Optional optionalA = bwmzVar2.a(eygaVar2);
                                    if (optionalA.isEmpty()) {
                                        cqceVar.r("The received message is not a valid resent message.");
                                        ((bwey) bwmzVar2.i.b()).c(basd.a(((atuy) atysVar3).a.j), 47);
                                        throw new bwnp("Invalid resent message request.");
                                    }
                                    basd basdVar = (basd) optionalA.get();
                                    MessageCoreData messageCoreDataX = ((baxe) bwmzVar2.e.b()).x(basdVar);
                                    if (messageCoreDataX == null) {
                                        cqceVar.r("The original message is not found or invalid for resending.");
                                        ((bwey) bwmzVar2.i.b()).c(basd.a(((atuy) atysVar3).a.j), 48);
                                        throw new bwnp("The original message is not found for the resent message.");
                                    }
                                    bojh bojhVarR = ((bakt) bwmzVar2.f.b()).r(messageCoreDataX.A());
                                    if (bojhVarR == null) {
                                        cqceVar.r("The original conversation is not found.");
                                        ((bwey) bwmzVar2.i.b()).c(basd.a(((atuy) atysVar3).a.j), 48);
                                        throw new bwnp("Conversation is not found for the resent message.");
                                    }
                                    cqbd cqbdVarA = cqceVar.a();
                                    cqbdVarA.I("Found the existing conversation.");
                                    cqbdVarA.c(bojhVarR.C());
                                    cqbdVarA.r();
                                    if (TextUtils.isEmpty(bojhVarR.ae())) {
                                        ((bwey) bwmzVar2.i.b()).d(basd.a(((atuy) atysVar3).a.j), basdVar, 54);
                                        throw new bwnp("Missing group Id.");
                                    }
                                    if (TextUtils.isEmpty(bojhVarR.ad())) {
                                        ((bwey) bwmzVar2.i.b()).d(basd.a(((atuy) atysVar3).a.j), basdVar, 55);
                                        throw new bwnp("Missing group conference uri.");
                                    }
                                    atyr atyrVarD = atysVar3.d();
                                    aufe aufeVar = (aufe) ((atuy) atysVar3).a.toBuilder();
                                    aubn aubnVar = (aubn) aubq.a.createBuilder();
                                    String strAd = bojhVarR.ad();
                                    strAd.getClass();
                                    aubnVar.copyOnWrite();
                                    aubq aubqVar = (aubq) aubnVar.instance;
                                    aubqVar.b |= 2;
                                    aubqVar.d = strAd;
                                    aubp aubpVar = aubp.GROUP;
                                    aubnVar.copyOnWrite();
                                    aubq aubqVar2 = (aubq) aubnVar.instance;
                                    aubqVar2.c = aubpVar.f;
                                    aubqVar2.b |= 1;
                                    aubq aubqVar3 = (aubq) aubnVar.build();
                                    aufeVar.copyOnWrite();
                                    aufh aufhVar = (aufh) aufeVar.instance;
                                    aubqVar3.getClass();
                                    aufhVar.f = aubqVar3;
                                    aufhVar.c |= 8;
                                    String strAe = bojhVarR.ae();
                                    strAe.getClass();
                                    aufeVar.copyOnWrite();
                                    aufh aufhVar2 = (aufh) aufeVar.instance;
                                    aufhVar2.c |= 512;
                                    aufhVar2.k = strAe;
                                    atyrVarD.c((aufh) aufeVar.build());
                                    return atyrVarD.d();
                                }
                            }, bwmzVar.c).i(new eooz() { // from class: bwmv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj) {
                                    final atys atysVar3 = (atys) obj;
                                    aufh aufhVarB = atysVar3.b();
                                    bwmz bwmzVar2 = bwmzVar;
                                    return bwmzVar2.k.b(aufhVarB).h(new ejvr() { // from class: bwmw
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj2) {
                                            atyr atyrVarD = atysVar3.d();
                                            atyrVarD.c((aufh) obj2);
                                            return atyrVarD.d();
                                        }
                                    }, bwmzVar2.b);
                                }
                            }, bwmzVar.b).h(new ejvr() { // from class: bwig
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Multi-variable search result rejected for r7v23, resolved type: E */
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:43:0x0188  */
                                @Override // defpackage.ejvr
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final Object apply(Object obj) {
                                    Optional optionalEmpty;
                                    eyfx eyfxVar;
                                    atys atysVar3 = (atys) obj;
                                    basd basdVarA2 = basd.a(((atuy) atysVar2).a.j);
                                    cqce cqceVar = bwmz.a;
                                    cqceVar.m("Updating the original message");
                                    eyfx eyfxVar2 = eyfxVarB;
                                    eyga eygaVar2 = eyfxVar2.f;
                                    if (eygaVar2 == null) {
                                        eygaVar2 = eyga.a;
                                    }
                                    bwip bwipVar2 = bwipVar;
                                    eyfy eyfyVar = (eyfy) eygaVar2.toBuilder();
                                    civa civaVar = civa.ETOUFFEE_NAMESPACE;
                                    eyfyVar.b(civaVar.q);
                                    eyfw eyfwVar = (eyfw) eyfxVar2.toBuilder();
                                    eyfwVar.copyOnWrite();
                                    eyfx eyfxVar3 = (eyfx) eyfwVar.instance;
                                    eyga eygaVar3 = (eyga) eyfyVar.build();
                                    eygaVar3.getClass();
                                    eyfxVar3.f = eygaVar3;
                                    eyfxVar3.b |= 8;
                                    bwmz bwmzVar2 = bwipVar2.h;
                                    if (bwbv.f()) {
                                        eyga eygaVar4 = eyfxVar2.f;
                                        if (eygaVar4 == null) {
                                            eygaVar4 = eyga.a;
                                        }
                                        Optional optionalA = civb.a(eygaVar4, civaVar, "otk");
                                        if (optionalA.isEmpty()) {
                                            bwmz.a.r("Missing otk header.");
                                            ((bwey) bwmzVar2.i.b()).c(basdVarA2, 49);
                                            throw new IllegalStateException("The OTK header is missing.");
                                        }
                                        eyga eygaVar5 = eyfxVar2.f;
                                        if (eygaVar5 == null) {
                                            eygaVar5 = eyga.a;
                                        }
                                        Optional optionalA2 = bwmzVar2.a(eygaVar5);
                                        if (optionalA2.isEmpty() || ((basd) optionalA2.get()).i()) {
                                            ((bwey) bwmzVar2.i.b()).c(basdVarA2, 50);
                                            throw new IllegalStateException("The original message Id is missing.");
                                        }
                                        final basd basdVar = (basd) optionalA2.get();
                                        bwnt bwntVar = (bwnt) bwmzVar2.g.b();
                                        bsmq bsmqVarA = bsmv.a();
                                        bsmqVarA.A("getPendingMessageEnvelope");
                                        bsmqVarA.d(new Function() { // from class: bwnq
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                bsmu bsmuVar = (bsmu) obj2;
                                                bsmuVar.d(basdVar);
                                                bsmuVar.b(bvdv.FAILED_TO_DECRYPT);
                                                return bsmuVar;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        bsll bsllVar = bsmv.c;
                                        bsmqVarA.c(bsllVar.d, bsllVar.e);
                                        ekgb ekgbVarZ = bsmqVarA.b().z();
                                        if (ekgbVarZ.size() != 1 || ekgbVarZ.get(0) == 0) {
                                            optionalEmpty = Optional.empty();
                                        } else {
                                            bsjs bsjsVar = (bsjs) ekgbVarZ.get(0);
                                            if (bsjsVar.m() != null) {
                                                ContentType contentType = efne.b;
                                                if (contentType.h(bsjsVar.m())) {
                                                    String strN = bsjsVar.n();
                                                    if (TextUtils.isEmpty(strN)) {
                                                        cqbd cqbdVarE = bwnt.a.e();
                                                        cqbdVarE.I("No raw data in the pending file transfer.");
                                                        cqbdVarE.h(basdVar);
                                                        cqbdVarE.r();
                                                        optionalEmpty = Optional.empty();
                                                    } else {
                                                        ContentType contentType2 = efnf.a;
                                                        try {
                                                            efmx efmxVar = new efmx();
                                                            efmxVar.c(contentType);
                                                            efmxVar.b(evqs.A(strN));
                                                            Optional optional = ((AutoValue_FileTransferInformation) efnf.c(efmxVar.a())).c;
                                                            if (optional.isPresent()) {
                                                                optionalEmpty = Optional.of((eyfr) evsn.parseFrom(eyfr.a, (evqs) optional.get(), evrr.a()));
                                                            } else {
                                                                cqbd cqbdVarE2 = bwnt.a.e();
                                                                cqbdVarE2.I("No encrypted data in the pending file transfer.");
                                                                cqbdVarE2.h(basdVar);
                                                                cqbdVarE2.r();
                                                                optionalEmpty = Optional.empty();
                                                            }
                                                        } catch (efoc | evtj e) {
                                                            ((bwey) bwntVar.b.b()).c(basdVar, 52);
                                                            throw new IllegalStateException("Failed to parse the pending FT message.", e);
                                                        }
                                                    }
                                                } else {
                                                    String strN2 = bsjsVar.n();
                                                    if (TextUtils.isEmpty(strN2)) {
                                                        cqbd cqbdVarE3 = bwnt.a.e();
                                                        cqbdVarE3.I("No raw text in the pending message.");
                                                        cqbdVarE3.h(basdVar);
                                                        cqbdVarE3.r();
                                                        optionalEmpty = Optional.empty();
                                                    } else {
                                                        try {
                                                            optionalEmpty = Optional.of(bwir.a(strN2));
                                                        } catch (evtj e2) {
                                                            ((bwey) bwntVar.b.b()).c(basdVar, 52);
                                                            throw new IllegalStateException("Failed to parse the pending message.", e2);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (optionalEmpty.isEmpty()) {
                                            ((bwey) bwmzVar2.i.b()).c(basdVarA2, 51);
                                            throw new IllegalStateException("The pending message is missing:".concat(String.valueOf(basdVar.b)));
                                        }
                                        byte[] bArr = (byte[]) bwlb.a(nativeMessageEncryptorV2.decryptWithOneTimeKey(Scope.create(((bwkr) bwmzVar2.h.b()).b()), new SecureMessage(basd.e(basdVar), SecureMessageType.SECURE, ((eyfr) optionalEmpty.get()).c.I()), Base64.decode(((String) optionalA.get()).getBytes(StandardCharsets.UTF_8), 0), true));
                                        cqbd cqbdVarC = cqceVar.c();
                                        cqbdVarC.I("Decrypted the pending message.");
                                        cqbdVarC.h(basdVar);
                                        cqbdVarC.r();
                                        try {
                                            eyfx eyfxVar4 = (eyfx) evsn.parseFrom(eyfx.a, bArr, evrr.a());
                                            eyga eygaVar6 = eyfxVar4.f;
                                            if (eygaVar6 == null) {
                                                eygaVar6 = eyga.a;
                                            }
                                            civc civcVarB = civc.b(eygaVar6);
                                            civcVarB.e(civaVar, "original-message-id", basd.e(basdVar));
                                            eyga eygaVarC = civcVarB.c();
                                            String str = eyfxVar4.c;
                                            eyfwVar.copyOnWrite();
                                            eyfx eyfxVar5 = (eyfx) eyfwVar.instance;
                                            str.getClass();
                                            eyfxVar5.b |= 1;
                                            eyfxVar5.c = str;
                                            eyfwVar.copyOnWrite();
                                            eyfx eyfxVar6 = (eyfx) eyfwVar.instance;
                                            eygaVarC.getClass();
                                            eyfxVar6.f = eygaVarC;
                                            eyfxVar6.b |= 8;
                                            evqs evqsVar = eyfxVar4.e;
                                            eyfwVar.copyOnWrite();
                                            eyfx eyfxVar7 = (eyfx) eyfwVar.instance;
                                            evqsVar.getClass();
                                            eyfxVar7.b |= 4;
                                            eyfxVar7.e = evqsVar;
                                            eyfxVar = (eyfx) eyfwVar.build();
                                        } catch (evtj e3) {
                                            bwmz.a.r("Failed to parse the decrypted message");
                                            ((bwey) bwmzVar2.i.b()).c(basdVarA2, 53);
                                            throw new IllegalStateException("Failed to parse the decrypted pending message.", e3);
                                        }
                                    } else {
                                        bwmz.a.m("Otk receiver is not enabled.");
                                        ((ains) bwmzVar2.j.b()).e("Bugle.Etouffee.MonitoredNonExceptionalStates", bwby.a(2));
                                        eyfxVar = (eyfx) eyfwVar.build();
                                    }
                                    return new ejwj(atysVar3, eyfxVar);
                                }
                            }, bwipVar.j);
                        }
                    }
                } else {
                    eijuVarE = eijx.e(new ejwj(atysVar2, eyfxVarB));
                }
                return eijuVarE.i(new eooz() { // from class: bwic
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        eyga eygaVarA;
                        atys atysVarD;
                        int i;
                        eyga eygaVarA2;
                        ejwj ejwjVar = (ejwj) obj;
                        final atys atysVar3 = (atys) ejwjVar.a;
                        final eyfx eyfxVar = (eyfx) ejwjVar.b;
                        ContentType contentType = efne.e;
                        ContentType contentType2 = contentTypeE;
                        boolean zG = contentType.g(contentType2);
                        Optional optional = optionalOfNullable;
                        final bwip bwipVar2 = bwipVar;
                        if (zG || efne.c.g(contentType2) || efne.a.g(contentType2) || dfqc.a.g(contentType2)) {
                            if (eyfxVar == null) {
                                atysVarD = atysVar3;
                            } else {
                                if (bwipVar2.q.a()) {
                                    cbqc cbqcVar = (cbqc) bwipVar2.p.b();
                                    eyga eygaVar2 = eyfxVar.f;
                                    if (eygaVar2 == null) {
                                        eygaVar2 = eyga.a;
                                    }
                                    eyga eygaVar3 = atysVar3.b().l;
                                    if (eygaVar3 == null) {
                                        eygaVar3 = eyga.a;
                                    }
                                    eygaVarA = cbqcVar.a(eygaVar2, eygaVar3);
                                } else {
                                    eygaVarA = eyfxVar.f;
                                    if (eygaVarA == null) {
                                        eygaVarA = eyga.a;
                                    }
                                }
                                atyr atyrVarC = atys.c();
                                aufe aufeVar = (aufe) atysVar3.b().toBuilder();
                                aufeVar.copyOnWrite();
                                aufh aufhVar = (aufh) aufeVar.instance;
                                eygaVarA.getClass();
                                aufhVar.l = eygaVarA;
                                aufhVar.c |= 1024;
                                aufeVar.copyOnWrite();
                                ((aufh) aufeVar.instance).m = aufh.emptyProtobufList();
                                aubs aubsVar = (aubs) aubt.a.createBuilder();
                                aubx aubxVar = (aubx) bwipVar2.d.fH().fM(ContentType.e(eyfxVar.c));
                                aubsVar.copyOnWrite();
                                aubt aubtVar = (aubt) aubsVar.instance;
                                aubxVar.getClass();
                                aubtVar.c = aubxVar;
                                aubtVar.b |= 1;
                                evqs evqsVar = eyfxVar.e;
                                aubsVar.copyOnWrite();
                                aubt aubtVar2 = (aubt) aubsVar.instance;
                                evqsVar.getClass();
                                aubtVar2.b = 2 | aubtVar2.b;
                                aubtVar2.d = evqsVar;
                                aufeVar.b(aubsVar);
                                atyrVarC.c((aufh) aufeVar.build());
                                atysVarD = atyrVarC.d();
                            }
                            elpg elpgVar = atysVar3.b().o;
                            if (elpgVar == null) {
                                elpgVar = elpg.b;
                            }
                            return bwipVar2.f.c(atysVarD, bwip.a(optional, elpgVar));
                        }
                        if (!efne.b.g(contentType2)) {
                            if (dfqb.e(contentType2)) {
                                return bwip.d(atysVar3.b()).i(new eooz() { // from class: bwid
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        return ((bwbn) bwipVar2.b.b()).b((String) obj2);
                                    }
                                }, bwipVar2.k).i(new eooz() { // from class: bwie
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        eyfv eyfvVar;
                                        int i2;
                                        eyfu eyfuVarB;
                                        eyfu eyfuVar;
                                        bwet bwetVar;
                                        atys atysVar4 = atysVar3;
                                        NativeMessageEncryptorV2 nativeMessageEncryptorV22 = (NativeMessageEncryptorV2) obj2;
                                        aubq aubqVar = atysVar4.b().d;
                                        eyfx eyfxVar2 = eyfxVar;
                                        if (aubqVar == null) {
                                            aubqVar = aubq.a;
                                        }
                                        String str = aubqVar.d;
                                        elpg elpgVar2 = atysVar4.b().o;
                                        if (elpgVar2 == null) {
                                            elpgVar2 = elpg.b;
                                        }
                                        aubq aubqVar2 = atysVar4.b().f;
                                        if (aubqVar2 == null) {
                                            aubqVar2 = aubq.a;
                                        }
                                        aubp aubpVarB = aubp.b(aubqVar2.c);
                                        if (aubpVarB == null) {
                                            aubpVarB = aubp.UNKNOWN_TYPE;
                                        }
                                        boolean zEquals = aubpVarB.equals(aubp.GROUP);
                                        String str2 = atysVar4.b().j;
                                        try {
                                            eyfvVar = (eyfv) evsn.parseFrom(eyfv.a, eyfxVar2.e, evrr.a());
                                            ekrw ekrwVarH = bwet.b.h();
                                            ekrwVarH.X(eksq.a, "BugleE2eeEtouffee");
                                            ekrd ekrdVar = (ekrd) ekrwVarH;
                                            ekrdVar.X(cqnc.e, str2);
                                            ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/EncryptedRcsReceiptHandler", "handleEncryptedReceipt", 193, "EncryptedRcsReceiptHandler.java");
                                            String str3 = eyfvVar.c;
                                            eyfu eyfuVarB2 = eyfu.b(eyfvVar.d);
                                            if (eyfuVarB2 == null) {
                                                eyfuVarB2 = eyfu.UNKNOWN;
                                            }
                                            ekrdVar2.D("Received encrypted RCS report for message %s. Type: %s", str3, eyfuVarB2.name());
                                            i2 = eyfvVar.d;
                                            eyfuVarB = eyfu.b(i2);
                                            if (eyfuVarB == null) {
                                                eyfuVarB = eyfu.UNKNOWN;
                                            }
                                            eyfuVar = eyfu.SUCCESS;
                                            bwetVar = bwipVar2.e;
                                        } catch (evtj e) {
                                            bwet.a.o("Error while reading SIGNAL_SUCCESS proto.", e);
                                        }
                                        if (eyfuVarB != eyfuVar) {
                                            eyfu eyfuVarB3 = eyfu.b(i2);
                                            if (eyfuVarB3 == null) {
                                                eyfuVarB3 = eyfu.UNKNOWN;
                                            }
                                            if (eyfuVarB3 == eyfu.READ) {
                                                return ((ciwi) bwetVar.f.b()).a(new ChatSessionMessageEvent(-1L, eyfvVar.c, -1L, 50032, str, bwbv.g() && zEquals), cbqz.b, basd.a(str2), elpgVar2);
                                            }
                                            cqbd cqbdVarB = bwet.a.b();
                                            cqbdVarB.I("Unsupported receipt type");
                                            eyfu eyfuVarB4 = eyfu.b(eyfvVar.d);
                                            if (eyfuVarB4 == null) {
                                                eyfuVarB4 = eyfu.UNKNOWN;
                                            }
                                            cqbdVarB.A("receiptType", eyfuVarB4);
                                            cqbdVarB.r();
                                            return eijx.e(null);
                                        }
                                        bwetVar.e.e("Bugle.Etouffee.DeliveryImdn.ChatApi.Format", bwbx.a(2));
                                        String str4 = eyfxVar2.d;
                                        boolean z = bwbv.g() && zEquals;
                                        cqce cqceVar = bwet.a;
                                        cqbd cqbdVarC = cqceVar.c();
                                        cqbdVarC.I("Received encrypted delivery report (SIGNAL_SUCCESS)");
                                        cqbdVarC.A("acknowledgedMessageId", eyfvVar.c);
                                        cqbdVarC.r();
                                        StatusOr<HandleReceiptResult> statusOrHandleReceiptV2 = (z && bwbv.e()) ? nativeMessageEncryptorV22.handleReceiptV2(Scope.create(bwetVar.c.b()), new UserDevice(str, str4), bwjh.b(eyfvVar)) : nativeMessageEncryptorV22.handleReceipt(Scope.create(bwetVar.c.b()), new UserDevice(str, str4), bwjh.b(eyfvVar));
                                        if (!statusOrHandleReceiptV2.hasValue) {
                                            cqbd cqbdVarC2 = cqceVar.c();
                                            cqbdVarC2.I("Failed to process SIGNAL_SUCCESS.");
                                            cqbdVarC2.A("errorMessage", statusOrHandleReceiptV2.status.toString());
                                            cqbdVarC2.r();
                                        }
                                        if (z && bwbv.e()) {
                                            bwmz bwmzVar2 = (bwmz) bwetVar.d.b();
                                            MessageCoreData messageCoreDataY = ((baxe) bwmzVar2.e.b()).y(basd.a(eyfvVar.c));
                                            if (messageCoreDataY != null) {
                                                Optional optionalOf2 = (messageCoreDataY.cX() && messageCoreDataY.cB() && messageCoreDataY.cF() && !TextUtils.isEmpty(messageCoreDataY.aq())) ? Optional.of(messageCoreDataY.E()) : Optional.empty();
                                                String str5 = ((basd) optionalOf2.orElse(basd.a)).b;
                                                if (!TextUtils.isEmpty(str5) && !nativeMessageEncryptorV22.deleteMessageOneTimeKey(Scope.create(((bwkr) bwmzVar2.h.b()).b()), new UserDevice(str, str4), str5).f()) {
                                                    cqbd cqbdVarE = bwmz.a.e();
                                                    cqbdVarE.I("Failed to delete one time key.");
                                                    cqbdVarE.h((basd) optionalOf2.get());
                                                    cqbdVarE.r();
                                                }
                                            }
                                        }
                                        return ((ciwi) bwetVar.f.b()).a(new ChatSessionMessageEvent(-1L, eyfvVar.c, -1L, 50035, str, z), cbqz.b, basd.a(str2), elpgVar2);
                                    }
                                }, bwipVar2.j).h(new ejvr() { // from class: bwif
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        return atav.SUCCESS;
                                    }
                                }, eoqg.a);
                            }
                            bwipVar2.n.c(basd.a(atysVar3.b().j), 21);
                            return bwipVar2.f(atysVar3, Optional.empty());
                        }
                        ejwl.a(optional.isPresent());
                        ChatMessage chatMessage = (ChatMessage) optional.get();
                        basd basdVarA2 = basd.a(atysVar3.b().j);
                        try {
                            eyfp eyfpVar = (eyfp) evsn.parseFrom(eyfp.a, eyfxVar.e, evrr.a());
                            String[] strArr = bpio.a;
                            bpga bpgaVar = new bpga();
                            bpgaVar.r(basdVarA2);
                            bpgaVar.j(chatMessage.getContentType());
                            bpgaVar.i(chatMessage.getContent());
                            if ((eyfpVar.b & 2) != 0) {
                                eyfn eyfnVar = eyfpVar.d;
                                if (eyfnVar == null) {
                                    eyfnVar = eyfn.a;
                                }
                                bpgaVar.e(eyfnVar.c.I());
                                eyfn eyfnVar2 = eyfpVar.d;
                                if (eyfnVar2 == null) {
                                    eyfnVar2 = eyfn.a;
                                }
                                bpgaVar.d(eyfnVar2.d.I());
                                eyfn eyfnVar3 = eyfpVar.d;
                                if (eyfnVar3 == null) {
                                    eyfnVar3 = eyfn.a;
                                }
                                bpgaVar.f(eyfnVar3.e);
                            }
                            if ((eyfpVar.b & 1) != 0) {
                                eyfn eyfnVar4 = eyfpVar.c;
                                if (eyfnVar4 == null) {
                                    eyfnVar4 = eyfn.a;
                                }
                                bpgaVar.p(eyfnVar4.c.I());
                                eyfn eyfnVar5 = eyfpVar.c;
                                if (eyfnVar5 == null) {
                                    eyfnVar5 = eyfn.a;
                                }
                                bpgaVar.o(eyfnVar5.d.I());
                                eyfn eyfnVar6 = eyfpVar.c;
                                if (eyfnVar6 == null) {
                                    eyfnVar6 = eyfn.a;
                                }
                                bpgaVar.q(eyfnVar6.e);
                            }
                            bpgaVar.c();
                            try {
                                aubs aubsVar2 = (aubs) atysVar3.e().toBuilder();
                                atal atalVar = bwipVar2.d;
                                aubx aubxVar2 = (aubx) atalVar.fH().fM(ContentType.e(eyfxVar.c));
                                aubsVar2.copyOnWrite();
                                aubt aubtVar3 = (aubt) aubsVar2.instance;
                                aubxVar2.getClass();
                                aubtVar3.c = aubxVar2;
                                aubtVar3.b |= 1;
                                if ((eyfpVar.b & 4) != 0) {
                                    evqs evqsVar2 = eyfpVar.e;
                                    aubsVar2.copyOnWrite();
                                    aubt aubtVar4 = (aubt) aubsVar2.instance;
                                    evqsVar2.getClass();
                                    aubtVar4.b |= 2;
                                    aubtVar4.d = evqsVar2;
                                }
                                String strE = ((aubt) aubsVar2.instance).d.E();
                                ContentType contentType3 = efnf.a;
                                efmx efmxVar = new efmx();
                                efmxVar.c(efne.b);
                                efmxVar.b(evqs.A(strE));
                                FileTransferInformation fileTransferInformationC = efnf.c(efmxVar.a());
                                efho efhoVar = new efho(fileTransferInformationC);
                                if ((eyfpVar.b & 2) != 0) {
                                    efir efirVarC = ((AutoValue_FileTransferInformation) fileTransferInformationC).a.c();
                                    eyfn eyfnVar7 = eyfpVar.d;
                                    if (eyfnVar7 == null) {
                                        eyfnVar7 = eyfn.a;
                                    }
                                    i = 1;
                                    if ((eyfnVar7.b & 8) != 0) {
                                        efirVarC.e(eyfnVar7.f);
                                    }
                                    if ((eyfnVar7.b & 16) != 0) {
                                        aubx aubxVar3 = eyfnVar7.g;
                                        if (aubxVar3 == null) {
                                            aubxVar3 = aubx.a;
                                        }
                                        efirVarC.c((ContentType) atalVar.fM(aubxVar3));
                                    }
                                    efhoVar.c(efirVarC.i());
                                } else {
                                    i = 1;
                                }
                                Optional optional2 = ((AutoValue_FileTransferInformation) fileTransferInformationC).b;
                                if (optional2.isPresent() && (eyfpVar.b & 1) != 0) {
                                    efir efirVarC2 = ((FileInformation) optional2.get()).c();
                                    eyfn eyfnVar8 = eyfpVar.c;
                                    if (eyfnVar8 == null) {
                                        eyfnVar8 = eyfn.a;
                                    }
                                    if ((eyfnVar8.b & 16) != 0) {
                                        aubx aubxVar4 = eyfnVar8.g;
                                        if (aubxVar4 == null) {
                                            aubxVar4 = aubx.a;
                                        }
                                        efirVarC2.c((ContentType) atalVar.fM(aubxVar4));
                                    }
                                    efhoVar.e(efirVarC2.i());
                                }
                                evqs evqsVarA = evqs.A(((efmy) efnf.d(efhoVar.a())).a.E());
                                aubsVar2.copyOnWrite();
                                aubt aubtVar5 = (aubt) aubsVar2.instance;
                                aubtVar5.b |= 2;
                                aubtVar5.d = evqsVarA;
                                if (bwipVar2.q.a()) {
                                    cbqc cbqcVar2 = (cbqc) bwipVar2.p.b();
                                    eyga eygaVar4 = eyfxVar.f;
                                    if (eygaVar4 == null) {
                                        eygaVar4 = eyga.a;
                                    }
                                    eyga eygaVar5 = atysVar3.b().l;
                                    if (eygaVar5 == null) {
                                        eygaVar5 = eyga.a;
                                    }
                                    eygaVarA2 = cbqcVar2.a(eygaVar4, eygaVar5);
                                } else {
                                    eygaVarA2 = eyfxVar.f;
                                    if (eygaVarA2 == null) {
                                        eygaVarA2 = eyga.a;
                                    }
                                }
                                atyr atyrVarC2 = atys.c();
                                aufe aufeVar2 = (aufe) atysVar3.b().toBuilder();
                                aufeVar2.copyOnWrite();
                                aufh aufhVar2 = (aufh) aufeVar2.instance;
                                eygaVarA2.getClass();
                                aufhVar2.l = eygaVarA2;
                                aufhVar2.c |= 1024;
                                aufeVar2.copyOnWrite();
                                ((aufh) aufeVar2.instance).m = aufh.emptyProtobufList();
                                aufeVar2.b(aubsVar2);
                                atyrVarC2.c((aufh) aufeVar2.build());
                                atys atysVarD2 = atyrVarC2.d();
                                atal atalVar2 = bwipVar2.d;
                                aubx aubxVar5 = atysVar3.e().c;
                                if (aubxVar5 == null) {
                                    aubxVar5 = aubx.a;
                                }
                                ContentType contentType4 = (ContentType) atalVar2.fM(aubxVar5);
                                if (dfqb.a(contentType4)) {
                                    bwipVar2.i.e("Bugle.Etouffee.FileTransfer.Format", cmoj.a(2));
                                    bwey bweyVar2 = bwipVar2.n;
                                    if (bweyVar2.c.a()) {
                                        ((cbqh) bweyVar2.b.b()).c(basdVarA2, basd.a, 11, 3, 1);
                                    } else {
                                        bweyVar2.f(basdVarA2, basd.a, 11, 3, 1);
                                    }
                                } else if (efne.b.g(contentType4)) {
                                    bwipVar2.i.e("Bugle.Etouffee.FileTransfer.Format", cmoj.a(3));
                                    bwey bweyVar3 = bwipVar2.n;
                                    if (bweyVar3.c.a()) {
                                        ((cbqh) bweyVar3.b.b()).c(basdVarA2, basd.a, 12, 3, 1);
                                    } else {
                                        bweyVar3.f(basdVarA2, basd.a, 12, 3, 1);
                                    }
                                } else {
                                    bwipVar2.i.e("Bugle.Etouffee.FileTransfer.Format", cmoj.a(i));
                                }
                                Optional optionalOf2 = Optional.of(chatMessage);
                                elpg elpgVar2 = atysVar3.b().o;
                                if (elpgVar2 == null) {
                                    elpgVar2 = elpg.b;
                                }
                                return bwipVar2.f.c(atysVarD2, bwip.a(optionalOf2, elpgVar2));
                            } catch (efoc e) {
                                cqbd cqbdVarE = bwip.a.e();
                                cqbdVarE.I("Failed to deserialize the file transfer XML");
                                cqbdVarE.h(basdVarA2);
                                cqbdVarE.s(e);
                                bwipVar2.n.c(basdVarA2, 27);
                                bwipVar2.i.e("Bugle.Etouffee.DecryptionAborted.Reason", bwbw.MALFORMED_XML.y);
                                return eijx.e(atav.FAIL_NO_RETRY);
                            }
                        } catch (evtj e2) {
                            cqbd cqbdVarE2 = bwip.a.e();
                            cqbdVarE2.I("Unabled to parse the decrypted contents as a file transfer message");
                            cqbdVarE2.h(basdVarA2);
                            cqbdVarE2.s(e2);
                            bwipVar2.n.c(basdVarA2, 18);
                            bwipVar2.i.e("Bugle.Etouffee.DecryptionAborted.Reason", bwbw.INVALID_PROTOCOL_BUFFER.y);
                            return eijx.e(atav.FAIL_NO_RETRY);
                        }
                    }
                }, bwipVar.j);
            }
        }, this.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju f(final atys atysVar, Optional optional) {
        boolean zI = i(atysVar.b());
        chxn chxnVarF = chxo.F();
        chug chugVar = (chug) chxnVarF;
        chugVar.a = basd.a(atysVar.b().j);
        aubq aubqVar = atysVar.b().d;
        if (aubqVar == null) {
            aubqVar = aubq.a;
        }
        chxnVarF.l(aubqVar.d);
        aubq aubqVar2 = atysVar.b().d;
        if (aubqVar2 == null) {
            aubqVar2 = aubq.a;
        }
        chxnVarF.k(aubqVar2);
        evvp evvpVar = atysVar.b().n;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        chxnVarF.o(evxc.a(evvpVar));
        chxnVarF.j(this.r.f().toEpochMilli());
        chxnVarF.i();
        chxnVarF.e(zI);
        chxnVarF.p(0);
        aubp aubpVar = aubp.BOT;
        aubq aubqVar3 = atysVar.b().d;
        if (aubqVar3 == null) {
            aubqVar3 = aubq.a;
        }
        aubp aubpVarB = aubp.b(aubqVar3.c);
        if (aubpVarB == null) {
            aubpVarB = aubp.UNKNOWN_TYPE;
        }
        chxnVarF.f(aubpVar.equals(aubpVarB));
        eyga eygaVar = atysVar.b().l;
        if (eygaVar == null) {
            eygaVar = eyga.a;
        }
        chugVar.i = eygaVar;
        chxnVarF.h(113);
        elpg elpgVar = atysVar.b().o;
        if (elpgVar == null) {
            elpgVar = elpg.b;
        }
        chxnVarF.b(a(optional, elpgVar));
        chxnVarF.c(false);
        aubq aubqVar4 = atysVar.b().h;
        if (aubqVar4 == null) {
            aubqVar4 = aubq.a;
        }
        chxnVarF.m(aubqVar4);
        chxnVarF.d(false);
        chxnVarF.g(false);
        awky awkyVar = atysVar.b().e;
        if (awkyVar == null) {
            awkyVar = awky.a;
        }
        chxnVarF.n(awjj.a(awkyVar));
        if (((arph) this.t.b()).a()) {
            axfx axfxVar = atysVar.b().i;
            if (axfxVar == null) {
                axfxVar = axfx.a;
            }
            chugVar.c = awzn.a(axfxVar);
        }
        if (zI) {
            awso awsoVar = atysVar.b().g;
            if (awsoVar == null) {
                awsoVar = awso.a;
            }
            chugVar.e = awou.a(awsoVar);
        }
        if (bwbv.g()) {
            aubq aubqVar5 = atysVar.b().f;
            if (aubqVar5 == null) {
                aubqVar5 = aubq.a;
            }
            aubp aubpVarB2 = aubp.b(aubqVar5.c);
            if (aubpVarB2 == null) {
                aubpVarB2 = aubp.UNKNOWN_TYPE;
            }
            if (aubpVarB2.equals(aubp.GROUP)) {
                chugVar.f = atysVar.b().k;
                aubq aubqVar6 = atysVar.b().f;
                if (aubqVar6 == null) {
                    aubqVar6 = aubq.a;
                }
                chugVar.g = aubqVar6.d;
            }
        }
        evsz evszVar = new evsz(atysVar.b().q, aufh.a);
        chxnVarF.c(optional.isPresent() || evszVar.contains(aufg.POSITIVE_DELIVERY));
        chxnVarF.g(evszVar.contains(aufg.NEGATIVE_DELIVERY));
        return ((civx) this.s.b()).b(chxnVarF.r()).h(new ejvr() { // from class: bwio
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cqbd cqbdVarC = bwip.a.c();
                atys atysVar2 = atysVar;
                cqbdVarC.h(basd.a(atysVar2.b().j));
                cqbdVarC.g(atysVar2.b().k);
                cqbdVarC.I("Sent a receipt from Persistent Work Queue.");
                cqbdVarC.r();
                return atav.SUCCESS;
            }
        }, this.k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(bwkb bwkbVar, basd basdVar) {
        ChatMessage chatMessage = ((bwaw) bwkbVar).a;
        if (chatMessage == null || !dfqb.d(chatMessage.getContentType())) {
            return;
        }
        bwey bweyVar = this.n;
        if (bweyVar.c.a()) {
            ((cbqh) bweyVar.b.b()).c(basdVar, basd.a, 10, 11, 1);
        } else {
            bweyVar.f(basdVar, basd.a, 10, 11, 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j(aufh aufhVar) {
        if ((aufhVar.c & 4) == 0) {
            this.n.c(basd.a(aufhVar.j), 56);
            return false;
        }
        if (!i(aufhVar) || (aufhVar.c & 32) != 0) {
            return true;
        }
        this.n.c(basd.a(aufhVar.j), 57);
        return false;
    }
}
