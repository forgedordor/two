package defpackage;

import android.telephony.ims.RcsContactPresenceTuple;
import android.telephony.ims.RcsContactUceCapability;
import android.telephony.ims.RcsUceAdapter;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class aszd implements RcsUceAdapter.CapabilitiesCallback {
    final /* synthetic */ asze a;
    private final kog b;
    private final long c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aszd(asze aszeVar, kog kogVar, long j) {
        this.a = aszeVar;
        this.b = kogVar;
        this.c = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onCapabilitiesReceived(List list) {
        if (list.size() != 1) {
            this.b.c(new assm(String.format(Locale.US, "[Single Registration] Getting Capabilities failed: Expected 1 set but found: %d", Integer.valueOf(list.size()))));
            this.a.f(this.c);
            return;
        }
        this.b.b((RcsContactUceCapability) list.get(0));
        try {
            dewm dewmVar = this.a.f;
            long j = this.c;
            boolean zBooleanValue = ((Boolean) dewm.b.a()).booleanValue();
            RcsContactUceCapability rcsContactUceCapability = (RcsContactUceCapability) list.get(0);
            rcsContactUceCapability.getClass();
            int i = rcsContactUceCapability.getSourceType() == 1 ? 3 : 2;
            ewig ewigVar = (ewig) ewih.a.createBuilder();
            ewigVar.copyOnWrite();
            ewih ewihVar = (ewih) ewigVar.instance;
            ewihVar.b |= 1;
            ewihVar.e = j;
            ewigVar.copyOnWrite();
            ewih ewihVar2 = (ewih) ewigVar.instance;
            ewihVar2.f = 2;
            ewihVar2.b |= 2;
            ewigVar.copyOnWrite();
            ewih ewihVar3 = (ewih) ewigVar.instance;
            ewihVar3.g = 2;
            ewihVar3.b |= 4;
            ewiw ewiwVar = (ewiw) ewjd.a.createBuilder();
            ewiwVar.copyOnWrite();
            ewjd ewjdVar = (ewjd) ewiwVar.instance;
            ewjdVar.c = i - 1;
            ewjdVar.b |= 1;
            Iterable iterable = zBooleanValue ? (List) Collection.EL.stream(rcsContactUceCapability.getCapabilityTuples()).map(new Function() { // from class: dewl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
                /* JADX WARN: Removed duplicated region for block: B:68:0x0113  */
                @Override // java.util.function.Function
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object apply(Object obj) {
                    boolean z;
                    RcsContactPresenceTuple rcsContactPresenceTuple = (RcsContactPresenceTuple) obj;
                    ekgb ekgbVar = dewm.a;
                    ewjb ewjbVar = (ewjb) ewjc.a.createBuilder();
                    String status = rcsContactPresenceTuple.getStatus();
                    int iHashCode = status.hashCode();
                    boolean z2 = false;
                    if (iHashCode != -1357520532) {
                        z = (iHashCode == 3417674 && status.equals("open")) ? false : -1;
                    } else if (status.equals("closed")) {
                        z = true;
                    }
                    int i2 = 3;
                    int i3 = z ? !z ? 1 : 3 : 2;
                    ewjbVar.copyOnWrite();
                    ewjc ewjcVar = (ewjc) ewjbVar.instance;
                    ewjcVar.c = i3 - 1;
                    ewjcVar.b |= 1;
                    String serviceId = rcsContactPresenceTuple.getServiceId();
                    switch (serviceId.hashCode()) {
                        case -1894061638:
                            if (!serviceId.equals("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.gsma.sharedsketch")) {
                                z2 = -1;
                                break;
                            } else {
                                z2 = 11;
                                break;
                            }
                        case -1113169510:
                            if (serviceId.equals("org.openmobilealliance:IM-session")) {
                                z2 = 2;
                                break;
                            }
                            break;
                        case -988351499:
                            if (serviceId.equals("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.geosms")) {
                                z2 = 7;
                                break;
                            }
                            break;
                        case -674204134:
                            if (serviceId.equals(" org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.chatbot.sa")) {
                                z2 = 13;
                                break;
                            }
                            break;
                        case -574206978:
                            if (serviceId.equals("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.geopush")) {
                                z2 = 6;
                                break;
                            }
                            break;
                        case -536104323:
                            if (serviceId.equals("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.gsma.callunanswered")) {
                                z2 = 9;
                                break;
                            }
                            break;
                        case -213861647:
                            if (serviceId.equals("org.openmobilealliance:ChatSession")) {
                                z2 = 3;
                                break;
                            }
                            break;
                        case -200309971:
                            if (serviceId.equals("org.gsma.rcs.isbot")) {
                                z2 = 14;
                                break;
                            }
                            break;
                        case -198571962:
                            if (serviceId.equals("org.openmobilealliance:File-Transfer-HTTP")) {
                                z2 = 4;
                                break;
                            }
                            break;
                        case 106192030:
                            if (serviceId.equals("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.ftsms")) {
                                z2 = 5;
                                break;
                            }
                            break;
                        case 243804546:
                            if (serviceId.equals("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcs.chatbot")) {
                                z2 = 12;
                                break;
                            }
                            break;
                        case 882578614:
                            if (serviceId.equals("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.mmtel")) {
                                z2 = true;
                                break;
                            }
                            break;
                        case 1832186382:
                            if (serviceId.equals("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.gsma.sharedmap")) {
                                z2 = 10;
                                break;
                            }
                            break;
                        case 1937575655:
                            if (serviceId.equals("org.3gpp.urn:urn-7:3gpp-service.ims.icsi.gsma.callcomposer")) {
                                z2 = 8;
                                break;
                            }
                            break;
                        case 2057558326:
                            if (!serviceId.equals("org.3gpp.urn:urn-7:3gpp-application.ims.iari.rcse.dp")) {
                            }
                            break;
                    }
                    switch (z2) {
                        case false:
                            i2 = 2;
                            break;
                        case true:
                            break;
                        case true:
                            i2 = 4;
                            break;
                        case true:
                            i2 = 5;
                            break;
                        case true:
                            i2 = 6;
                            break;
                        case true:
                            i2 = 7;
                            break;
                        case true:
                            i2 = 8;
                            break;
                        case true:
                            i2 = 9;
                            break;
                        case true:
                            i2 = 10;
                            break;
                        case true:
                            i2 = 11;
                            break;
                        case true:
                            i2 = 12;
                            break;
                        case true:
                            i2 = 13;
                            break;
                        case true:
                            i2 = 14;
                            break;
                        case true:
                            i2 = 15;
                            break;
                        case true:
                            i2 = 16;
                            break;
                        default:
                            i2 = 1;
                            break;
                    }
                    ewjbVar.copyOnWrite();
                    ewjc ewjcVar2 = (ewjc) ewjbVar.instance;
                    int i4 = i2 - 1;
                    ewjcVar2.d = i4;
                    ewjcVar2.b = 2 | ewjcVar2.b;
                    int iA = ewiz.a(i4);
                    if (iA == 0 || iA == 1) {
                        String serviceId2 = rcsContactPresenceTuple.getServiceId();
                        ewjbVar.copyOnWrite();
                        ewjc ewjcVar3 = (ewjc) ewjbVar.instance;
                        serviceId2.getClass();
                        ewjcVar3.b |= 4;
                        ewjcVar3.e = serviceId2;
                    }
                    return (ewjc) ewjbVar.build();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(Collectors.toList()) : dewm.a;
            ewiwVar.copyOnWrite();
            ewjd ewjdVar2 = (ewjd) ewiwVar.instance;
            evtg evtgVar = ewjdVar2.f;
            if (!evtgVar.c()) {
                ewjdVar2.f = evsn.mutableCopy(evtgVar);
            }
            evpz.addAll(iterable, ewjdVar2.f);
            ewjd ewjdVar3 = (ewjd) ewiwVar.build();
            ewigVar.copyOnWrite();
            ewih ewihVar4 = (ewih) ewigVar.instance;
            ewjdVar3.getClass();
            ewihVar4.d = ewjdVar3;
            ewihVar4.c = 3;
            dewmVar.a((ewih) ewigVar.build());
        } catch (RuntimeException e) {
            dhja.r(new dhip("(SingleContactAdapterCallback)"), "[SR] there was an error logging the capabilities discovery id[%d] to clearcut: %s", Long.valueOf(this.c), e.getMessage());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onError(int i, long j) {
        boolean z = true;
        String str = String.format(Locale.US, "[Single Registration] Getting capabilities failed. Platform returned error code: %d", Integer.valueOf(i));
        if (i != 9 && i != 11 && i != 12) {
            z = false;
        }
        this.b.c(new assm(str, i, z));
        this.a.f.b(this.c, i, j);
    }

    public final void onComplete() {
    }
}
