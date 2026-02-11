package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import defpackage.dclc;
import defpackage.dclw;
import defpackage.dcxm;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PG */
/* loaded from: classes3.dex */
public class AuthenticationExtensions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthenticationExtensions> CREATOR = new dcxm();
    public final FidoAppIdExtension a;
    public final CableAuthenticationExtension b;
    public final UserVerificationMethodExtension c;
    public final GoogleMultiAssertionExtension d;
    public final GoogleSessionIdExtension e;
    public final GoogleSilentVerificationExtension f;
    public final DevicePublicKeyExtension g;
    public final GoogleTunnelServerIdExtension h;
    public final GoogleThirdPartyPaymentExtension i;
    public final PrfExtension j;
    public final SimpleTransactionAuthorizationExtension k;
    public final HmacSecretExtension l;
    public final PaymentExtension m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AuthenticationExtensions(FidoAppIdExtension fidoAppIdExtension, CableAuthenticationExtension cableAuthenticationExtension, UserVerificationMethodExtension userVerificationMethodExtension, GoogleMultiAssertionExtension googleMultiAssertionExtension, GoogleSessionIdExtension googleSessionIdExtension, GoogleSilentVerificationExtension googleSilentVerificationExtension, DevicePublicKeyExtension devicePublicKeyExtension, GoogleTunnelServerIdExtension googleTunnelServerIdExtension, GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension, PrfExtension prfExtension, SimpleTransactionAuthorizationExtension simpleTransactionAuthorizationExtension, HmacSecretExtension hmacSecretExtension, PaymentExtension paymentExtension) {
        this.a = fidoAppIdExtension;
        this.c = userVerificationMethodExtension;
        this.b = cableAuthenticationExtension;
        this.d = googleMultiAssertionExtension;
        this.e = googleSessionIdExtension;
        this.f = googleSilentVerificationExtension;
        this.g = devicePublicKeyExtension;
        this.h = googleTunnelServerIdExtension;
        this.i = googleThirdPartyPaymentExtension;
        this.j = prfExtension;
        this.k = simpleTransactionAuthorizationExtension;
        this.l = hmacSecretExtension;
        this.m = paymentExtension;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AuthenticationExtensions a(JSONObject jSONObject) {
        PrfExtension prfExtension;
        PrfExtension prfExtensionA;
        CableAuthenticationExtension cableAuthenticationExtension;
        DevicePublicKeyExtension devicePublicKeyExtension;
        FidoAppIdExtension fidoAppIdExtension = jSONObject.has("fidoAppIdExtension") ? new FidoAppIdExtension(jSONObject.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
        if (jSONObject.has("appid")) {
            fidoAppIdExtension = new FidoAppIdExtension(jSONObject.getString("appid"));
        }
        FidoAppIdExtension fidoAppIdExtension2 = fidoAppIdExtension;
        if (jSONObject.has("prf")) {
            if (jSONObject.has("prfAlreadyHashed")) {
                throw new JSONException("both prf and prfAlreadyHashed extensions found");
            }
            prfExtensionA = PrfExtension.a(jSONObject.getJSONObject("prf"), false);
        } else {
            if (!jSONObject.has("prfAlreadyHashed")) {
                prfExtension = null;
                if (jSONObject.has("cableAuthenticationExtension")) {
                    cableAuthenticationExtension = null;
                } else {
                    JSONArray jSONArray = jSONObject.getJSONArray("cableAuthenticationExtension");
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        arrayList.add(new CableAuthenticationData(jSONObject2.getLong(BusinessInfoDatabaseConstants.BusinessInfoMetadataTableConstants.Columns.VERSION), Base64.decode(jSONObject2.getString("clientEid"), 11), Base64.decode(jSONObject2.getString("authenticatorEid"), 11), Base64.decode(jSONObject2.getString("sessionPreKey"), 11)));
                    }
                    cableAuthenticationExtension = new CableAuthenticationExtension(arrayList);
                }
                UserVerificationMethodExtension userVerificationMethodExtension = !jSONObject.has("userVerificationMethodExtension") ? new UserVerificationMethodExtension(jSONObject.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")) : null;
                GoogleMultiAssertionExtension googleMultiAssertionExtension = !jSONObject.has("google_multiAssertionExtension") ? new GoogleMultiAssertionExtension(jSONObject.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")) : null;
                GoogleSessionIdExtension googleSessionIdExtension = !jSONObject.has("google_sessionIdExtension") ? new GoogleSessionIdExtension(jSONObject.getJSONObject("google_sessionIdExtension").getInt("sessionId")) : null;
                GoogleSilentVerificationExtension googleSilentVerificationExtension = !jSONObject.has("google_silentVerificationExtension") ? new GoogleSilentVerificationExtension(jSONObject.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")) : null;
                if (jSONObject.has("devicePublicKeyExtension")) {
                    devicePublicKeyExtension = null;
                } else {
                    jSONObject.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                    devicePublicKeyExtension = new DevicePublicKeyExtension();
                }
                return new AuthenticationExtensions(fidoAppIdExtension2, cableAuthenticationExtension, userVerificationMethodExtension, googleMultiAssertionExtension, googleSessionIdExtension, googleSilentVerificationExtension, devicePublicKeyExtension, !jSONObject.has("google_tunnelServerIdExtension") ? new GoogleTunnelServerIdExtension(jSONObject.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject.has("google_thirdPartyPaymentExtension") ? new GoogleThirdPartyPaymentExtension(jSONObject.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, prfExtension, jSONObject.has("txAuthSimple") ? new SimpleTransactionAuthorizationExtension(jSONObject.getString("txAuthSimple")) : null, null, !jSONObject.has("payment") ? new PaymentExtension(jSONObject.getJSONObject("payment").getBoolean("isPayment")) : null);
            }
            prfExtensionA = PrfExtension.a(jSONObject.getJSONObject("prfAlreadyHashed"), true);
        }
        prfExtension = prfExtensionA;
        if (jSONObject.has("cableAuthenticationExtension")) {
        }
        if (!jSONObject.has("userVerificationMethodExtension")) {
        }
        if (!jSONObject.has("google_multiAssertionExtension")) {
        }
        if (!jSONObject.has("google_sessionIdExtension")) {
        }
        if (!jSONObject.has("google_silentVerificationExtension")) {
        }
        if (jSONObject.has("devicePublicKeyExtension")) {
        }
        if (!jSONObject.has("google_tunnelServerIdExtension")) {
        }
        if (!jSONObject.has("google_thirdPartyPaymentExtension")) {
        }
        if (!jSONObject.has("payment")) {
        }
        return new AuthenticationExtensions(fidoAppIdExtension2, cableAuthenticationExtension, userVerificationMethodExtension, googleMultiAssertionExtension, googleSessionIdExtension, googleSilentVerificationExtension, devicePublicKeyExtension, !jSONObject.has("google_tunnelServerIdExtension") ? new GoogleTunnelServerIdExtension(jSONObject.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject.has("google_thirdPartyPaymentExtension") ? new GoogleThirdPartyPaymentExtension(jSONObject.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, prfExtension, jSONObject.has("txAuthSimple") ? new SimpleTransactionAuthorizationExtension(jSONObject.getString("txAuthSimple")) : null, null, !jSONObject.has("payment") ? new PaymentExtension(jSONObject.getJSONObject("payment").getBoolean("isPayment")) : null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensions)) {
            return false;
        }
        AuthenticationExtensions authenticationExtensions = (AuthenticationExtensions) obj;
        return dclc.a(this.a, authenticationExtensions.a) && dclc.a(this.b, authenticationExtensions.b) && dclc.a(this.c, authenticationExtensions.c) && dclc.a(this.d, authenticationExtensions.d) && dclc.a(this.e, authenticationExtensions.e) && dclc.a(this.f, authenticationExtensions.f) && dclc.a(this.g, authenticationExtensions.g) && dclc.a(this.h, authenticationExtensions.h) && dclc.a(this.i, authenticationExtensions.i) && dclc.a(this.j, authenticationExtensions.j) && dclc.a(this.k, authenticationExtensions.k) && dclc.a(this.l, authenticationExtensions.l) && dclc.a(this.m, authenticationExtensions.m);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        PaymentExtension paymentExtension = this.m;
        SimpleTransactionAuthorizationExtension simpleTransactionAuthorizationExtension = this.k;
        PrfExtension prfExtension = this.j;
        GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension = this.i;
        GoogleTunnelServerIdExtension googleTunnelServerIdExtension = this.h;
        DevicePublicKeyExtension devicePublicKeyExtension = this.g;
        GoogleSilentVerificationExtension googleSilentVerificationExtension = this.f;
        GoogleSessionIdExtension googleSessionIdExtension = this.e;
        GoogleMultiAssertionExtension googleMultiAssertionExtension = this.d;
        UserVerificationMethodExtension userVerificationMethodExtension = this.c;
        CableAuthenticationExtension cableAuthenticationExtension = this.b;
        return "AuthenticationExtensions{\n fidoAppIdExtension=" + String.valueOf(this.a) + ", \n cableAuthenticationExtension=" + String.valueOf(cableAuthenticationExtension) + ", \n userVerificationMethodExtension=" + String.valueOf(userVerificationMethodExtension) + ", \n googleMultiAssertionExtension=" + String.valueOf(googleMultiAssertionExtension) + ", \n googleSessionIdExtension=" + String.valueOf(googleSessionIdExtension) + ", \n googleSilentVerificationExtension=" + String.valueOf(googleSilentVerificationExtension) + ", \n devicePublicKeyExtension=" + String.valueOf(devicePublicKeyExtension) + ", \n googleTunnelServerIdExtension=" + String.valueOf(googleTunnelServerIdExtension) + ", \n googleThirdPartyPaymentExtension=" + String.valueOf(googleThirdPartyPaymentExtension) + ", \n prfExtension=" + String.valueOf(prfExtension) + ", \n simpleTransactionAuthorizationExtension=" + String.valueOf(simpleTransactionAuthorizationExtension) + ", \n paymentExtension=" + String.valueOf(paymentExtension) + "}";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        FidoAppIdExtension fidoAppIdExtension = this.a;
        int iA = dclw.a(parcel);
        dclw.k(parcel, 2, fidoAppIdExtension, i, false);
        dclw.k(parcel, 3, this.b, i, false);
        dclw.k(parcel, 4, this.c, i, false);
        dclw.k(parcel, 5, this.d, i, false);
        dclw.k(parcel, 6, this.e, i, false);
        dclw.k(parcel, 7, this.f, i, false);
        dclw.k(parcel, 8, this.g, i, false);
        dclw.k(parcel, 9, this.h, i, false);
        dclw.k(parcel, 10, this.i, i, false);
        dclw.k(parcel, 11, this.j, i, false);
        dclw.k(parcel, 12, this.k, i, false);
        dclw.k(parcel, 13, this.l, i, false);
        dclw.k(parcel, 14, this.m, i, false);
        dclw.c(parcel, iA);
    }
}
