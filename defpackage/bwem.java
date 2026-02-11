package defpackage;

import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.ims.rcsservice.chatsession.message.ChatMessage;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.communication.synapse.security.scytale.NativeMessageEncryptorV2;
import j$.util.Collection;
import j$.util.function.Function$CC;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwem extends cmpn {
    public static final cqce a = cqce.g("BugleE2eeEtouffee", "EncryptedRcsMessageConverter");
    public final fcsu b;
    public final fcsu c;
    public final bwjw d;
    public final eosc e;
    public final eosc f;
    public final ains g;
    public final bwkc h;
    public final bwey i;
    public final auau j;
    public final efnk k;
    public final fcsu l;
    private final bwln o;
    private final eosc p;
    private final ataj q;
    private final alrj r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwem(fcsu fcsuVar, fcsu fcsuVar2, bwln bwlnVar, bwjw bwjwVar, eosc eoscVar, eosc eoscVar2, eosc eoscVar3, ains ainsVar, efob efobVar, ataj atajVar, atak atakVar, alrj alrjVar, bwkc bwkcVar, bwey bweyVar, auau auauVar, fcsu fcsuVar3) {
        super(efobVar, atakVar, eoscVar3);
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.o = bwlnVar;
        this.d = bwjwVar;
        this.e = eoscVar;
        this.p = eoscVar2;
        this.f = eoscVar3;
        this.g = ainsVar;
        this.q = atajVar;
        this.r = alrjVar;
        this.h = bwkcVar;
        this.i = bweyVar;
        this.j = auauVar;
        this.l = fcsuVar3;
        this.k = new efnk((dflp) fcsuVar3.b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final eiju a(final basd basdVar, final aubq aubqVar, final ekgb ekgbVar, final byte[] bArr, final String str, final elss elssVar, final eyga eygaVar, final boolean z) {
        if (!bwbv.g()) {
            ejwl.m(!z, "Only 1:1 conversations can be encrypted");
        }
        return this.o.a(aubqVar.d).i(new eooz() { // from class: bwel
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                String str2 = (String) obj;
                boolean zIsEmpty = TextUtils.isEmpty(str2);
                bwem bwemVar = this.a;
                basd basdVar2 = basdVar;
                if (zIsEmpty) {
                    bwemVar.g.e("Bugle.Etouffee.Encryption.Failure.Reason", 1);
                    bwemVar.i.e(basdVar2, 3);
                }
                eyga eygaVar2 = eygaVar;
                boolean z2 = z;
                elss elssVar2 = elssVar;
                String str3 = str;
                ekgb ekgbVar2 = ekgbVar;
                aubq aubqVar2 = aubqVar;
                byte[] bArr2 = bArr;
                ejwl.m(true ^ TextUtils.isEmpty(str2), "Failed to retrieve local registration ID");
                return bwemVar.b(bArr2, str2, aubqVar2, basdVar2, ekgbVar2, str3, false, elssVar2, z2, eygaVar2);
            }
        }, this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final eiju b(final byte[] bArr, final String str, final aubq aubqVar, final basd basdVar, final ekgb ekgbVar, final String str2, final boolean z, final elss elssVar, final boolean z2, eyga eygaVar) {
        final eyga eygaVar2;
        eieu eieuVarK = eiiy.k("EtouffeeMessageConverter#convert");
        if (eygaVar == null) {
            try {
                eygaVar2 = eyga.a;
            } finally {
            }
        } else {
            eygaVar2 = eygaVar;
        }
        eiju eijuVarF = c(ekgbVar, z2).i(new eooz() { // from class: bweg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:16:0x008c  */
            @Override // defpackage.eooz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final ListenableFuture a(Object obj) {
                ekib ekibVar;
                ekot ekotVar = (ekot) obj;
                eyfw eyfwVar = (eyfw) eyfx.a.createBuilder();
                eyfwVar.copyOnWrite();
                eyfx eyfxVar = (eyfx) eyfwVar.instance;
                String str3 = str;
                str3.getClass();
                eyfxVar.b |= 2;
                eyfxVar.d = str3;
                eyfwVar.copyOnWrite();
                eyfx eyfxVar2 = (eyfx) eyfwVar.instance;
                eyfxVar2.b |= 1;
                eyfxVar2.c = str2;
                evqs evqsVarX = evqs.x(bArr);
                eyfwVar.copyOnWrite();
                eyfx eyfxVar3 = (eyfx) eyfwVar.instance;
                eyfxVar3.b |= 4;
                eyfxVar3.e = evqsVarX;
                eyfwVar.copyOnWrite();
                eyfx eyfxVar4 = (eyfx) eyfwVar.instance;
                eyga eygaVar3 = eygaVar2;
                eygaVar3.getClass();
                eyfxVar4.f = eygaVar3;
                eyfxVar4.b |= 8;
                eyfx eyfxVar5 = (eyfx) eyfwVar.build();
                final bwau bwauVar = new bwau();
                if (eyfxVar5 == null) {
                    throw new NullPointerException("Null secretMessage");
                }
                basd basdVar2 = basdVar;
                bwauVar.a = eyfxVar5;
                if (basdVar2 == null) {
                    throw new NullPointerException("Null rcsMessageId");
                }
                bwauVar.b = basdVar2;
                if (str3 == null) {
                    throw new NullPointerException("Null localRegistrationId");
                }
                bwauVar.c = str3;
                ekotVar.getClass();
                if (ekotVar.A()) {
                    ekibVar = ekdz.a;
                } else if (ekotVar instanceof ekib) {
                    ekib ekibVar2 = (ekib) ekotVar;
                    if (ekibVar2.E()) {
                        Set<Map.Entry> setEntrySet = ekotVar.w().entrySet();
                        if (setEntrySet.isEmpty()) {
                            ekibVar = ekdz.a;
                        } else {
                            ekgi ekgiVar = new ekgi(setEntrySet.size());
                            int size = 0;
                            for (Map.Entry entry : setEntrySet) {
                                Object key = entry.getKey();
                                ekhx ekhxVarO = ekhx.o((Collection) entry.getValue());
                                if (!ekhxVarO.isEmpty()) {
                                    ekgiVar.i(key, ekhxVarO);
                                    size += ekhxVarO.size();
                                }
                            }
                            ekibVar = new ekib(ekgiVar.c(), size);
                        }
                    } else {
                        ekibVar = ekibVar2;
                    }
                }
                if (ekibVar == null) {
                    throw new NullPointerException("Null normalizedDestinationWithRegistrations");
                }
                boolean z3 = z2;
                elss elssVar2 = elssVar;
                boolean z4 = z;
                bwauVar.d = ekibVar;
                bwauVar.e = z4;
                bwauVar.f = z3;
                bwauVar.i = (byte) 3;
                if (elssVar2 == null) {
                    throw new NullPointerException("Null messageType");
                }
                final aubq aubqVar2 = aubqVar;
                final bwem bwemVar = this.a;
                bwauVar.g = elssVar2;
                return ((bwbn) bwemVar.b.b()).b(aubqVar2.d).i(new eooz() { // from class: bwek
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        eyfx eyfxVar6;
                        basd basdVar3;
                        String str4;
                        ekib ekibVar3;
                        elss elssVar3;
                        NativeMessageEncryptorV2 nativeMessageEncryptorV2;
                        NativeMessageEncryptorV2 nativeMessageEncryptorV22 = (NativeMessageEncryptorV2) obj2;
                        if (nativeMessageEncryptorV22 == null) {
                            throw new NullPointerException("Null messageEncryptor");
                        }
                        bwau bwauVar2 = (bwau) bwauVar;
                        bwauVar2.h = nativeMessageEncryptorV22;
                        if (bwauVar2.i == 3 && (eyfxVar6 = bwauVar2.a) != null && (basdVar3 = bwauVar2.b) != null && (str4 = bwauVar2.c) != null && (ekibVar3 = bwauVar2.d) != null && (elssVar3 = bwauVar2.g) != null && (nativeMessageEncryptorV2 = bwauVar2.h) != null) {
                            aubq aubqVar3 = aubqVar2;
                            final bwem bwemVar2 = bwemVar;
                            final bwav bwavVar = new bwav(eyfxVar6, basdVar3, str4, ekibVar3, bwauVar2.e, bwauVar2.f, elssVar3, nativeMessageEncryptorV2);
                            bwkn bwknVar = (bwkn) bwemVar2.c.b();
                            aubqVar3.getClass();
                            return auvw.c(bwknVar.a, fcyi.a, fdjz.a, new bwkl(bwknVar, bwavVar, aubqVar3, null)).h(new ejvr() { // from class: bwed
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj3) {
                                    eyfr eyfrVar = (eyfr) obj3;
                                    String str5 = ((Boolean) bwbt.m.e()).booleanValue() ? (String) bwbt.n.e() : "";
                                    bwkk bwkkVar = bwavVar;
                                    bwav bwavVar2 = (bwav) bwkkVar;
                                    return new ChatMessage(bwemVar2.h.b(), bwir.b(eyfrVar, str5), basd.e(bwavVar2.b), bwavVar2.g == elss.READ_REPORT);
                                }
                            }, bwemVar2.e);
                        }
                        StringBuilder sb = new StringBuilder();
                        if (bwauVar2.a == null) {
                            sb.append(" secretMessage");
                        }
                        if (bwauVar2.b == null) {
                            sb.append(" rcsMessageId");
                        }
                        if (bwauVar2.c == null) {
                            sb.append(" localRegistrationId");
                        }
                        if (bwauVar2.d == null) {
                            sb.append(" normalizedDestinationWithRegistrations");
                        }
                        if ((bwauVar2.i & 1) == 0) {
                            sb.append(" isReceipt");
                        }
                        if ((bwauVar2.i & 2) == 0) {
                            sb.append(" forceOtk");
                        }
                        if (bwauVar2.g == null) {
                            sb.append(" messageType");
                        }
                        if (bwauVar2.h == null) {
                            sb.append(" messageEncryptor");
                        }
                        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                    }
                }, bwemVar.e);
            }
        }, this.p).f(Throwable.class, new eooz() { // from class: bweh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                cqbd cqbdVarE = bwem.a.e();
                cqbdVarE.I("Failed to send an encrypted message.");
                cqbdVarE.N("participants messaging identity destinations", Collection.EL.stream(ekgbVar).map(new Function() { // from class: bweb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return ((alqm) obj2).toString();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }));
                cqbdVarE.A("rcsMessageId", basdVar);
                cqbdVarE.r();
                return eijx.d((Throwable) obj);
            }
        }, eoqg.a);
        eieuVarK.b(eijuVarF);
        eieuVarK.close();
        return eijuVarF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final eiju c(final ekgb ekgbVar, final boolean z) {
        return eijx.g(new Callable() { // from class: bwea
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.d.c(ekgbVar, z);
            }
        }, this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmpn
    public final eiju d(MessageCoreData messageCoreData, asrg asrgVar) {
        return e(cmpj.a(messageCoreData), asrgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmpn
    public final eiju e(cmpk cmpkVar, asrg asrgVar) throws Throwable {
        if (!cmpkVar.c) {
            return super.e(cmpkVar, asrgVar);
        }
        ekgb ekgbVarZ = this.r.z(asrgVar);
        boolean zD = asrgVar.d();
        eieu eieuVarK = eiiy.k("EtouffeeMessageConverter#toChat");
        try {
            try {
                eiju eijuVarA = a(cmpkVar.a, cmpkVar.d, ekgbVarZ, cmpkVar.b.getBytes(), "text/plain", elss.TEXT, cmpkVar.e, zD);
                eieuVarK.b(eijuVarA);
                eieuVarK.close();
                ejvr ejvrVar = new ejvr() { // from class: bwei
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        return ataj.a((ChatMessage) obj);
                    }
                };
                eosc eoscVar = this.f;
                return eijuVarA.h(ejvrVar, eoscVar).e(IllegalStateException.class, new ejvr() { // from class: bwej
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        throw new cmph((IllegalStateException) obj);
                    }
                }, eoscVar);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                try {
                    eieuVarK.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
