package com.google.android.ims.provisioning.config;

import defpackage.dgis;
import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class ImsConfiguration implements Serializable {
    private static final long serialVersionUID = -746053072179571299L;
    public String mAuthDigestPassword;
    public String mAuthDigestRealm;
    public String mAuthDigestUsername;
    public String mAuthenticationScheme;
    public String mDomain;
    public String mPcscfAddress;
    public int mPcsfPort;
    public String mPrivateIdentity;
    public String mPsMediaTransport;
    public String mPsRtpTransport;
    public String mPsSipTransport;
    public String mPublicIdentity;
    public String mUserName;
    public String mWifiMediaTransport;
    public String mWifiRtpTransport;
    public String mWifiSipTransport;
    public int mT1 = 500;
    public int mT2 = 9500;
    public int mT4 = 10000;
    public int mLocalSipPort = 5762;
    public float mQ = 0.0f;
    public boolean mKeepAlive = false;
    public String mPhoneContext = "";
    public int mRegRetryBaseTime = 1800;
    public int mRegRetryMaxTime = 3600;
    public String mNatUrlFmt = "sip";
    public String mIntUrlFmt = "sip";
    public boolean rcsVolteSingleRegistration = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ImsConfiguration a(dgis dgisVar) {
        ImsConfiguration imsConfiguration = new ImsConfiguration();
        imsConfiguration.e(dgisVar.v());
        imsConfiguration.c(dgisVar.t());
        imsConfiguration.d(dgisVar.u());
        imsConfiguration.i(dgisVar.A());
        imsConfiguration.g(dgisVar.y());
        imsConfiguration.h(dgisVar.z());
        imsConfiguration.mT1 = dgisVar.f();
        imsConfiguration.mT2 = dgisVar.g();
        imsConfiguration.mT4 = dgisVar.h();
        imsConfiguration.mPrivateIdentity = dgisVar.s();
        imsConfiguration.f(dgisVar.w(), dgisVar.x());
        imsConfiguration.mDomain = dgisVar.n();
        imsConfiguration.mQ = dgisVar.a();
        imsConfiguration.mPcscfAddress = dgisVar.q();
        imsConfiguration.mPcsfPort = dgisVar.c();
        imsConfiguration.mKeepAlive = dgisVar.B();
        imsConfiguration.mPhoneContext = dgisVar.r();
        imsConfiguration.mAuthenticationScheme = dgisVar.m();
        imsConfiguration.mAuthDigestUsername = dgisVar.l();
        imsConfiguration.mAuthDigestPassword = dgisVar.j();
        imsConfiguration.mAuthDigestRealm = dgisVar.k();
        imsConfiguration.mRegRetryBaseTime = dgisVar.d();
        imsConfiguration.mRegRetryMaxTime = dgisVar.e();
        imsConfiguration.mNatUrlFmt = dgisVar.p();
        imsConfiguration.mIntUrlFmt = dgisVar.o();
        imsConfiguration.rcsVolteSingleRegistration = dgisVar.C();
        return imsConfiguration;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(int i) {
        return i == 0 ? "tel" : "sip";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String j(String str) {
        char c;
        int iHashCode = str.hashCode();
        if (iHashCode != -169334160) {
            c = (iHashCode == 2376292 && str.equals("MSRP")) ? (char) 0 : (char) 65535;
        } else if (str.equals("MSRPoTLS")) {
            c = 1;
        }
        return c != 0 ? c != 1 ? "unknown" : "MSRPoTLS" : "MSRP";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String k(String str) {
        char c;
        int iHashCode = str.hashCode();
        if (iHashCode != 81486) {
            c = (iHashCode == 2554139 && str.equals("SRTP")) ? (char) 1 : (char) 65535;
        } else if (str.equals("RTP")) {
            c = 0;
        }
        return c != 0 ? c != 1 ? "unknown" : "SRTP" : "RTP";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String l(String str) {
        char c;
        int iHashCode = str.hashCode();
        if (iHashCode != -1479406420) {
            if (iHashCode != -1479406138) {
                c = (iHashCode == -1479405428 && str.equals("SIPoUDP")) ? (char) 2 : (char) 65535;
            } else if (str.equals("SIPoTLS")) {
                c = 1;
            }
        } else if (str.equals("SIPoTCP")) {
            c = 0;
        }
        return c != 0 ? c != 1 ? c != 2 ? "unknown" : "SIPoUDP" : "SIPoTLS" : "SIPoTCP";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str) {
        this.mPsMediaTransport = j(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str) {
        this.mPsRtpTransport = k(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(String str) {
        this.mPsSipTransport = l(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(String str, String str2) {
        this.mPublicIdentity = str;
        this.mUserName = str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(String str) {
        this.mWifiMediaTransport = j(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(String str) {
        this.mWifiRtpTransport = k(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(String str) {
        this.mWifiSipTransport = l(str);
    }
}
