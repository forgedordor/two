package defpackage;

import android.content.Context;
import android.net.Uri;
import android.telephony.ims.ImsException;
import android.telephony.ims.ImsManager;
import android.telephony.ims.RcsContactPresenceTuple;
import android.telephony.ims.RcsContactUceCapability;
import android.telephony.ims.RcsUceAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import j$.util.function.Function$CC;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class asze implements asxy, aszp {
    public final Context a;
    public final chwq b;
    public final asvj c;
    public final eosc d;
    public final cogw e;
    public final dewm f;
    private final Random g = new Random();
    private final awlc h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asze(Context context, eosc eoscVar, chwq chwqVar, asvj asvjVar, cogw cogwVar, dewm dewmVar, awlc awlcVar) {
        this.a = context;
        this.b = chwqVar;
        this.c = asvjVar;
        this.d = eoscVar;
        this.e = cogwVar;
        this.f = dewmVar;
        this.h = awlcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.asxy
    public final eiju a(Iterable iterable) {
        return eijx.d(new IllegalStateException("getBatchCapabilities not supported for SingleReg."));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.asxy
    public final eiju b(final aubq aubqVar) {
        final long jNextLong = this.g.nextLong();
        eiju eijuVarG = eiju.g(kol.a(new koi() { // from class: asyy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00bb  */
            @Override // defpackage.koi
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object a(kog kogVar) throws assm {
                Uri uri;
                ewig ewigVar = (ewig) ewih.a.createBuilder();
                ewigVar.copyOnWrite();
                ewih ewihVar = (ewih) ewigVar.instance;
                ewihVar.b |= 1;
                long j = jNextLong;
                ewihVar.e = j;
                ewigVar.copyOnWrite();
                ewih ewihVar2 = (ewih) ewigVar.instance;
                ewihVar2.f = 2;
                ewihVar2.b |= 2;
                ewigVar.copyOnWrite();
                ewih ewihVar3 = (ewih) ewigVar.instance;
                ewihVar3.g = 1;
                ewihVar3.b |= 4;
                ewih ewihVar4 = (ewih) ewigVar.build();
                asze aszeVar = this.a;
                aszeVar.f.a(ewihVar4);
                int iE = aszeVar.b.g().e();
                if (!craf.e) {
                    throw new assm("[Single Registration] Version S or higher is only supported");
                }
                ImsManager imsManagerM59m = aee$$ExternalSyntheticApiModelOutline0.m59m(aszeVar.a.getSystemService(aee$$ExternalSyntheticApiModelOutline0.m62m()));
                if (imsManagerM59m == null) {
                    throw new assm("[Single Registration] Unable to get UCE adapter from the platform.");
                }
                aubq aubqVar2 = aubqVar;
                RcsUceAdapter uceAdapter = imsManagerM59m.getImsRcsManager(iE).getUceAdapter();
                if ((2 & aubqVar2.b) == 0) {
                    throw new IllegalArgumentException("No rcs identifier found in ChatEndpoint");
                }
                String str = aubqVar2.d;
                aubp aubpVarB = aubp.b(aubqVar2.c);
                if (aubpVarB == null) {
                    aubpVarB = aubp.UNKNOWN_TYPE;
                }
                int iOrdinal = aubpVarB.ordinal();
                if (iOrdinal == 1) {
                    uri = Uri.parse("tel:".concat(String.valueOf(str)));
                } else {
                    if (iOrdinal != 3) {
                        aubp aubpVarB2 = aubp.b(aubqVar2.c);
                        if (aubpVarB2 == null) {
                            aubpVarB2 = aubp.UNKNOWN_TYPE;
                        }
                        throw new IllegalArgumentException("Unsupported endpoint type: ".concat(String.valueOf(aubpVarB2.name())));
                    }
                    cqce cqceVar = cmvy.a;
                    if (alwh.i(str)) {
                        uri = Uri.parse("sip:".concat(String.valueOf(str)));
                    }
                }
                uceAdapter.requestAvailability(uri, aszeVar.d, new aszd(aszeVar, kogVar, j));
                return "SingleRegistrationNetworkCapabilitiesProvider.getCapabilities";
            }
        }));
        eooz eoozVar = new eooz() { // from class: asyz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                asva asvaVarA;
                ekgb ekgbVar;
                asze aszeVar = this.a;
                RcsContactUceCapability rcsContactUceCapability = (RcsContactUceCapability) obj;
                Instant instantF = aszeVar.e.f();
                int capabilityMechanism = rcsContactUceCapability.getCapabilityMechanism();
                asvj asvjVar = aszeVar.c;
                if (capabilityMechanism == 1) {
                    List<RcsContactPresenceTuple> capabilityTuples = rcsContactUceCapability.getCapabilityTuples();
                    HashSet hashSet = new HashSet();
                    for (RcsContactPresenceTuple rcsContactPresenceTuple : capabilityTuples) {
                        if (rcsContactPresenceTuple == null) {
                            ((eksl) ((eksl) asvj.a.j()).h("com/google/android/apps/messaging/shared/chatapi/capabilities/converter/RcsCapabilitiesConverter", "convertTupleListToRcsCapabilities", 73, "RcsCapabilitiesConverter.java")).q("[SR] Received a null presence capabilities tuple.");
                        } else if (!"closed".equals(rcsContactPresenceTuple.getStatus())) {
                            asvd asvdVar = new asvd();
                            asvdVar.b(rcsContactPresenceTuple.getServiceId());
                            asvdVar.c(rcsContactPresenceTuple.getServiceVersion());
                            asvg asvgVarA = asvdVar.a();
                            ekgp ekgpVar = (ekgp) asvjVar.b.a.get();
                            if (ekgpVar.containsKey(asvgVarA)) {
                                ekgbVar = (ekgb) ekgpVar.get(asvgVarA);
                            } else {
                                int i = ekgb.d;
                                ekgbVar = ekoe.a;
                            }
                            hashSet.addAll(ekgbVar);
                            RcsContactPresenceTuple.ServiceCapabilities serviceCapabilities = rcsContactPresenceTuple.getServiceCapabilities();
                            if (serviceCapabilities != null && asvgVarA.equals(asvk.m) && serviceCapabilities.isVideoCapable()) {
                                hashSet.add("video");
                            }
                        }
                    }
                    if (!hashSet.contains("urn%3Aurn-7%3A3gpp-application.ims.iari.rcs.fthttp")) {
                        hashSet.remove("urn%3Aurn-7%3A3gpp-service.ims.icsi.oma.cpm.session.group");
                    }
                    asvaVarA = asvj.a(asvjVar.c.a(hashSet));
                } else {
                    asvaVarA = asvj.a(asvjVar.c.a(rcsContactUceCapability.getFeatureTags()));
                }
                int i2 = asts.b;
                aste asteVar = new aste();
                asteVar.c(asvaVarA);
                asteVar.b(instantF);
                return eijx.e(asteVar.a());
            }
        };
        eosc eoscVar = this.d;
        return eijuVarG.i(eoozVar, eoscVar).f(IllegalArgumentException.class, new eooz() { // from class: asza
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                this.a.f(jNextLong);
                return eijx.d(new assm("[Single Registration] Failed to force the platform to make a network exchange", (IllegalArgumentException) obj));
            }
        }, eoscVar).f(aee$$ExternalSyntheticApiModelOutline0.m73m$1(), new eooz() { // from class: aszb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                asze aszeVar = this.a;
                long j = jNextLong;
                ImsException imsExceptionM58m = aee$$ExternalSyntheticApiModelOutline0.m58m(obj);
                aszeVar.f(j);
                return eijx.d(new assm("[Single Registration] Failed to force the platform to make a network exchange", imsExceptionM58m));
            }
        }, eoscVar).f(SecurityException.class, new eooz() { // from class: aszc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                this.a.f(jNextLong);
                return eijx.d(new assm("[Single Registration] Failed to force the platform to make a network exchange", (SecurityException) obj));
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.asxy
    public final /* synthetic */ Object c(Iterable iterable, fcxy fcxyVar) {
        return asxw.a(this, iterable, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aszp
    public final eiju d(final aubq aubqVar) {
        eiju eijuVarB = b(aubqVar);
        eooz eoozVar = new eooz() { // from class: asyu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return this.a.e(aubqVar, (asts) obj);
            }
        };
        eosc eoscVar = this.d;
        return eijuVarB.i(eoozVar, eoscVar).h(new ejvr() { // from class: asyv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return aszo.ONLINE;
            }
        }, eoqg.a).f(assm.class, new eooz() { // from class: asyw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                assm assmVar = (assm) obj;
                int i = assmVar.b;
                if (i == 3 || i == 4) {
                    return eijx.e(aszo.OFFLINE);
                }
                if (i != 7) {
                    return eijx.d(assmVar);
                }
                aubq aubqVar2 = aubqVar;
                asze aszeVar = this.a;
                return aszeVar.e(aubqVar2, asts.e(aszeVar.e.f())).h(new ejvr() { // from class: asyx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        return aszo.NOT_RCS;
                    }
                }, eoqg.a);
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju e(final aubq aubqVar, final asts astsVar) {
        return this.h.a(new Function() { // from class: asyt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((asvl) obj).b(aubqVar, astsVar);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(long j) {
        this.f.b(j, -1, -1L);
    }
}
