package defpackage;

import android.content.Context;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfzp extends dfyu {
    private final int l;
    private final int m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfzp(Context context, int i, devr devrVar, dhip dhipVar, deym deymVar) {
        int i2;
        super(context, i, devrVar, dhipVar, deymVar);
        int i3 = i - 1;
        if (i3 != 0) {
            i2 = 1;
            if (i3 != 1) {
                i2 = i3 != 4 ? 8 : 17;
            }
        } else {
            i2 = 0;
        }
        this.l = i2;
        this.m = i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyu
    public final int b() {
        return this.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyu
    public final int c() {
        return this.l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.dfyu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() throws UnknownHostException {
        NetworkInfo networkInfoD;
        Network network;
        Network[] networkArrI;
        LinkProperties linkProperties;
        if (this.k == 1) {
            Context context = this.f;
            dhip dhipVar = this.j;
            dhkv dhkvVarG = dhkv.g(context);
            dhja.d(dhipVar, "Mobile network interface data state = %s", Integer.valueOf(dhkvVarG.b()));
            if (dhkvVarG.b() != 2) {
                dhja.d(this.j, "Mobile network interface is not available", new Object[0]);
                this.e.d();
            } else {
                try {
                    int i = this.l;
                    ArrayList arrayList = new ArrayList();
                    dhkr dhkrVarD = d();
                    try {
                        for (Network network2 : dhkrVarD.i()) {
                            NetworkInfo networkInfoE = dhkrVarD.e(network2);
                            if (networkInfoE == null) {
                                dhja.r(this.j, "fillLinkProperties: network info is null for network [%s]", network2);
                            } else if (networkInfoE.getType() != i) {
                                dhja.d(this.j, "fillLinkProperties: network[%s] network type [%d] does not match expected network type [%d]", network2, Integer.valueOf(networkInfoE.getType()), Integer.valueOf(i));
                            } else {
                                NetworkCapabilities networkCapabilitiesC = dhkrVarD.c(network2);
                                if (networkCapabilitiesC == null) {
                                    dhja.r(this.j, "fillLinkProperties: No network capabilities available for network [%s]", network2);
                                } else if (dfyu.k(networkCapabilitiesC)) {
                                    dhja.l(this.j, "fillLinkProperties: Found usable network[%s] of type [%d]", network2, Integer.valueOf(i));
                                    LinkProperties linkPropertiesA = dhkrVarD.a(network2);
                                    if (linkPropertiesA != null) {
                                        arrayList.add(linkPropertiesA);
                                    }
                                } else {
                                    dhja.r(this.j, "fillLinkProperties: Insufficient network capabilities for network[%s]", network2);
                                }
                            }
                        }
                    } catch (dhkf e) {
                        dhja.t(e, this.j, "Can't fill link properties, missing permissions", new Object[0]);
                    }
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            linkProperties = null;
                            break;
                        }
                        linkProperties = (LinkProperties) arrayList.get(i2);
                        List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
                        if (linkAddresses != null) {
                            Iterator<LinkAddress> it = linkAddresses.iterator();
                            InetAddress inetAddress = null;
                            while (it.hasNext()) {
                                InetAddress address = it.next().getAddress();
                                if (!address.isLoopbackAddress() && !address.isLinkLocalAddress()) {
                                    if ((dfog.P() || !(address instanceof Inet4Address)) && (!dfog.P() || !(address instanceof Inet6Address))) {
                                        inetAddress = address;
                                    }
                                    inetAddress = address;
                                    break;
                                }
                            }
                            if (inetAddress != null) {
                                devr devrVar = this.e;
                                devrVar.d();
                                this.h = linkProperties.getInterfaceName();
                                devrVar.e(inetAddress.getHostAddress());
                                dhja.l(this.j, "Setting up network interface (%s), IP address: %s", String.valueOf(this.h), dhiz.IP_ADDRESS.c(inetAddress));
                                break;
                            }
                            dhja.r(this.j, "preferredAddress is null", new Object[0]);
                        }
                        i2++;
                    }
                    if (linkProperties != null) {
                        i(linkProperties);
                    }
                } catch (NoSuchMethodException e2) {
                    dhja.t(e2, this.j, "Failed to setup network interface, trying a workaround", new Object[0]);
                    int i3 = this.l;
                    try {
                        networkInfoD = d().d();
                    } catch (dhkf e3) {
                        dhja.t(e3, this.j, "Can't get active network info, missing permissions", new Object[0]);
                        networkInfoD = null;
                    }
                    if (networkInfoD != null && i3 == networkInfoD.getType()) {
                        try {
                            InetAddress localHost = InetAddress.getLocalHost();
                            this.h = a.g(i3, "workaround-if-for-type-");
                            dhip dhipVar2 = this.j;
                            dhja.d(dhipVar2, "INTERFACE NAME=%s", this.h);
                            this.e.e(localHost.getHostAddress());
                            dhja.l(dhipVar2, "Set IP address via fallback: %s", dhiz.IP_ADDRESS.c(localHost.getHostAddress()));
                        } catch (Exception e4) {
                            dhja.j(e4, this.j, "Workaround failed, too.", new Object[0]);
                        }
                    }
                }
                if (this.e.a == null) {
                    dhja.d(this.j, "No valid ip address was found for this interface: [%s], resetting the network interface name in order to do a full setup next time", this.h);
                    network = null;
                    this.h = null;
                } else {
                    network = null;
                }
                int i4 = this.l;
                dhkq dhkqVarF = dhkq.f(this.f);
                try {
                    Network networkB = dhkqVarF.b();
                    if (networkB == null) {
                        networkArrI = dhkqVarF.i();
                    } else {
                        Network[] networkArrI2 = dhkqVarF.i();
                        int length = networkArrI2.length;
                        Object[] objArrA = eknx.a(networkArrI2, length + 1);
                        objArrA[0] = networkB;
                        System.arraycopy(networkArrI2, 0, objArrA, 1, length);
                        networkArrI = (Network[]) objArrA;
                    }
                    for (Network network3 : networkArrI) {
                        if (network3 != null) {
                            NetworkInfo networkInfoE2 = dhkqVarF.e(network3);
                            NetworkCapabilities networkCapabilitiesC2 = dhkqVarF.c(network3);
                            if (networkInfoE2 != null && networkInfoE2.getType() == i4 && networkCapabilitiesC2 != null && dfyu.k(networkCapabilitiesC2)) {
                                network = network3;
                                break;
                            }
                        }
                    }
                } catch (dhkf e5) {
                    dhja.t(e5, this.j, "Can't get network info, missing permissions", new Object[0]);
                }
                dhja.r(this.j, "NetworkType %d not found.", Integer.valueOf(i4));
                this.g = network;
            }
        }
        if (((Boolean) dfyu.a.a()).booleanValue()) {
            return;
        }
        ewmv ewmvVarA = dfzb.a(this.k);
        ewms ewmsVarF = f();
        int iA = a();
        deym deymVar = this.i;
        dhja.o("Logging NIF initialized: %s, %s, IPv%d", ewmvVarA, ewmsVarF, Integer.valueOf(iA));
        deymVar.m((ewmw) deymVar.p(2, ewmvVarA, ewmsVarF, iA).build());
    }
}
