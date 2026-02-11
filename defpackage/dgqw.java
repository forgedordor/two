package defpackage;

import android.text.TextUtils;
import androidx.car.app.model.Alert;
import com.android.vcard.VCardConstants;
import com.google.android.ims.provisioning.config.CapabilityConfiguration;
import com.google.android.ims.provisioning.config.ChatbotConfiguration;
import com.google.android.ims.provisioning.config.Configuration;
import com.google.android.ims.provisioning.config.ImsConfiguration;
import com.google.android.ims.provisioning.config.InstantMessageConfiguration;
import com.google.android.ims.provisioning.config.MediaConfiguration;
import com.google.android.ims.provisioning.config.MlsConfiguration;
import com.google.android.ims.provisioning.config.PresenceConfiguration;
import com.google.android.ims.provisioning.config.SecondaryDeviceConfiguration;
import com.google.android.ims.provisioning.config.ServerMessage;
import com.google.android.ims.provisioning.config.ServicesConfiguration;
import com.google.android.ims.provisioning.config.UserExperienceConfiguration;
import com.google.android.ims.provisioning.config.WelcomeMessage;
import com.google.android.ims.provisioning.config.XdmsConfiguration;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Stack;
import java.util.function.Consumer;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgqw {
    private final dhjz f;
    private final crmx g;
    private final fcsu h;
    private static final dhip b = new dhip("OMACPRcsConfigParser");
    private static final String[] c = {BusinessInfoDatabaseConstants.BusinessInfoMetadataTableConstants.Columns.VERSION, "validity"};
    private static final String[] d = {"imSessionStart", "ftWarnSize", "MaxSizeFileTr"};
    public static final dfny a = dfnv.b("override_config_validity_for_debug");
    private static final dfny e = dfnv.b("log_warning_on_invalid_public_user_identity");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgqw(crmx crmxVar, fcsu fcsuVar) {
        this.g = crmxVar;
        this.h = fcsuVar;
        this.f = new dhjz(crmxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static final void b(dgir dgirVar, dgij dgijVar) throws dgqu {
        if (dgijVar == null) {
            throw new dgqu("Unable to parse transportProto, source characteristic is null", 1);
        }
        dgij dgijVarC = dgijVar.c("transportProto");
        dgirVar.q(dgqt.a(dgijVarC, "psSignalling"));
        dgirVar.p(dgqt.a(dgijVarC, "psRTMedia"));
        dgirVar.o(dgqt.a(dgijVarC, "psMedia"));
        dgirVar.C(dgqt.a(dgijVarC, "wifiSignalling"));
        dgirVar.B(dgqt.a(dgijVarC, "wifiRTMedia"));
        dgirVar.A(dgqt.a(dgijVarC, "wifiMedia"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static dgij c(dgij dgijVar) {
        dgij dgijVarC = dgijVar.c("SERVICEPROVIDEREXT");
        if (dgijVarC == null) {
            return null;
        }
        return dgijVarC.c("joyn");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static dgij d(dgqx dgqxVar) {
        dgij dgijVarD = dgqxVar.d("AppId", "ap2002");
        if (dgijVarD == null) {
            dgijVarD = dgqxVar.d("Name", "RCS-e settings");
        }
        return dgijVarD == null ? dgqxVar.d("Name", "RCS settings") : dgijVarD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static dgij e(dgij dgijVar) {
        return dgijVar.c("UX");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static dgqx f(InputStream inputStream) throws XmlPullParserException, dgqu, IOException {
        dgqx dgqxVar = new dgqx();
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, "utf-8");
            xmlPullParserNewPullParser.nextTag();
            String name = xmlPullParserNewPullParser.getName();
            Stack stack = new Stack();
            int iNextTag = xmlPullParserNewPullParser.nextTag();
            dgij dgijVarB = null;
            while (!xmlPullParserNewPullParser.getName().equals(name)) {
                String name2 = xmlPullParserNewPullParser.getName();
                if (iNextTag == 2) {
                    if (name2.equals("param") || name2.equals("parm")) {
                        if (dgijVarB == null) {
                            dgijVarB = null;
                        } else {
                            String attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "name");
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(null, BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.VALUE);
                            if (attributeValue != null && attributeValue2 != null) {
                                dgijVarB.a.add(new dgii(attributeValue, attributeValue2));
                            }
                        }
                        xmlPullParserNewPullParser.nextTag();
                    } else if (name2.equals("characteristic")) {
                        String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(null, BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
                        if (attributeValue3 == null) {
                            throw new dgqu((String) null, 1);
                        }
                        dgijVarB = dgijVarB == null ? dgqxVar.b(attributeValue3) : dgijVarB.b(attributeValue3);
                        stack.push(dgijVarB);
                    } else {
                        continue;
                    }
                } else if (iNextTag == 3 && name2.equals("characteristic")) {
                    stack.pop();
                    dgijVarB = stack.isEmpty() ? null : (dgij) stack.peek();
                }
                iNextTag = xmlPullParserNewPullParser.nextTag();
            }
            return dgqxVar;
        } catch (XmlPullParserException e2) {
            throw new IOException("Error while parsing document: ".concat(String.valueOf(e2.getMessage())), e2.getCause());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void g(dgij dgijVar, dgiq dgiqVar) {
        dgij dgijVarC = dgijVar.c("CAPDISCOVERY");
        if (dgijVarC != null) {
            CapabilityConfiguration capabilityConfiguration = new CapabilityConfiguration();
            capabilityConfiguration.mPollingPeriod = dgijVarC.a("pollingPeriod", 0);
            capabilityConfiguration.mCapInfoExpiry = dgijVarC.a("capInfoExpiry", 0);
            capabilityConfiguration.mNonRcsCapInfoExpiry = dgijVarC.a("nonRCScapInfoExpiry", 0);
            int iA = dgijVarC.a("defaultDisc", 0);
            if (iA == 0) {
                capabilityConfiguration.mPresenceDiscovery = false;
            } else if (iA == 1) {
                capabilityConfiguration.mPresenceDiscovery = true;
            } else {
                dhja.r(b, "Invalid parameter value defaultDisc:%d", Integer.valueOf(iA));
                capabilityConfiguration.mPresenceDiscovery = false;
            }
            capabilityConfiguration.disableInitialAddressBookScan = dgijVarC.a("disableInitialAddressBookScan", 0) == 1;
            dgij dgijVarC2 = dgijVarC.c("Ext");
            dgij dgijVarC3 = dgijVarC2 == null ? null : dgijVarC2.c("joyn");
            if (dgijVarC3 != null) {
                capabilityConfiguration.msgCapValidity = dgijVarC3.a("msgCapValidity", 5);
            }
            ((Configuration) dgiqVar).mCapabilityDiscoveryConfiguration = capabilityConfiguration;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void h(dgij dgijVar, dgiq dgiqVar) throws dgqu {
        dgij dgijVarC = dgijVar.c("IM");
        dgqt.b(dgijVarC, d);
        if (dgijVarC != null) {
            InstantMessageConfiguration instantMessageConfiguration = new InstantMessageConfiguration();
            instantMessageConfiguration.mImCapAlwaysOn = dgijVarC.a("imCapAlwaysON", 0) == 1;
            instantMessageConfiguration.mFullGroupSandFSupported = dgijVarC.a("GroupChatFullStandFwd", 0) == 1;
            instantMessageConfiguration.mImWarnSF = dgijVarC.a("imWarnSF", 0) == 1;
            instantMessageConfiguration.mImSessionStart = dgijVarC.a("imSessionStart", 0);
            instantMessageConfiguration.mChatAuth = dgijVarC.a("ChatAuth", 0) == 1;
            instantMessageConfiguration.mSmsFallBackAuth = dgijVarC.a("SmsFallBackAuth", 0) == 1;
            instantMessageConfiguration.mAutoAccept = dgijVarC.a("AutAccept", 0) == 1;
            instantMessageConfiguration.mAutoAcceptGroupChat = dgijVarC.a("AutAcceptGroupChat", 1) == 1;
            int iA = dgijVarC.a("MaxSize", Alert.DURATION_SHOW_INDEFINITELY);
            instantMessageConfiguration.mMaxSize1to1 = dgijVarC.a("MaxSize1to1", iA);
            instantMessageConfiguration.mMaxSize1toM = dgijVarC.a("MaxSize1toM", iA);
            int iA2 = dgijVarC.a("TimerIdle", 120);
            instantMessageConfiguration.mTimerIdleSecs = iA2;
            dhip dhipVar = b;
            dhja.d(dhipVar, "Instant Message Session TimerIdle: %d", Integer.valueOf(iA2));
            instantMessageConfiguration.mPublishPresenceCap = dgijVarC.a("pres-srv-cap", 0) == 1;
            instantMessageConfiguration.mMaxAdhocGroupSize = dgijVarC.a("max_adhoc_group_size", Alert.DURATION_SHOW_INDEFINITELY);
            String strE = dgijVarC.e("deferred-msg-func-uri");
            if (strE == null || strE.trim().length() == 0) {
                instantMessageConfiguration.mDeferredMessageFunctionUri = null;
            } else {
                if (!strE.startsWith("sip:") && !strE.startsWith("sips:")) {
                    strE = "sip:".concat(strE);
                }
                instantMessageConfiguration.mDeferredMessageFunctionUri = strE;
            }
            String strE2 = dgijVarC.e("conf-fcty-uri");
            if (strE2 == null) {
                throw new dgqu("conferenceFactoryUri cannot be set to null.", 1);
            }
            instantMessageConfiguration.mConferenceFactoryUri = strE2;
            instantMessageConfiguration.mExploderUri = dgijVarC.e("exploder-uri");
            instantMessageConfiguration.mFileTransferAutoAcceptSupported = dgijVarC.a("ftAutAccept", 1) == 1;
            instantMessageConfiguration.mMaxSizeFileTransfer = dgijVarC.a("MaxSizeFileTr", 0) * 1024;
            instantMessageConfiguration.mWarnSizeFileTransfer = dgijVarC.a("ftWarnSize", 0) * 1024;
            instantMessageConfiguration.mFtCapAlwaysOn = dgijVarC.a("ftCapAlwaysON", 0) == 1;
            String strE3 = dgijVarC.e("ftDefaultMech");
            String str = "http";
            if (!"http".equalsIgnoreCase(strE3)) {
                if ("msrp".equalsIgnoreCase(strE3)) {
                    str = "msrp";
                } else {
                    dhja.q("Invalid parameter ftDefaultMech:%s. Falling back to HTTP.", String.valueOf(strE3));
                }
            }
            instantMessageConfiguration.mFtDefaultMechanism = str;
            instantMessageConfiguration.mDefaultSharingMethod = dgijVarC.a("ftHTTPFallback", -1);
            instantMessageConfiguration.mFtStoreAndForwardEnabled = dgijVarC.a("ftStAndFwEnabled", 0) == 1;
            instantMessageConfiguration.mFtThumbnailSupported = dgijVarC.a("ftThumb", 0) == 1;
            instantMessageConfiguration.mMaxConcurrentSession = dgijVarC.a("MaxConcurrentSession", -1);
            String strE4 = dgijVarC.e("ftHTTPCSURI");
            if (strE4 != null) {
                instantMessageConfiguration.mFtHttpContentServerUri = strE4;
            }
            String strE5 = dgijVarC.e("ftHTTPCSUser");
            if (strE5 != null) {
                instantMessageConfiguration.mFtHttpContentServerUser = strE5;
            }
            String strE6 = dgijVarC.e("ftHTTPCSPwd");
            if (strE6 != null) {
                instantMessageConfiguration.mFtHttpContentServerPassword = strE6;
            }
            instantMessageConfiguration.mChatRevokeTimer = dgijVarC.a("ChatRevokeTimer", 0);
            int iA3 = dgijVarC.a("imMsgTech", 0);
            if (iA3 == 0) {
                instantMessageConfiguration.mMessageTech = 0;
            } else if (iA3 == 1) {
                instantMessageConfiguration.mMessageTech = 1;
            } else {
                dhja.r(dhipVar, "Invalid parameter value imMsgTech:%d", Integer.valueOf(iA3));
                instantMessageConfiguration.mMessageTech = 0;
            }
            ((Configuration) dgiqVar).mInstantMessageConfiguration = instantMessageConfiguration;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void i(dgqx dgqxVar, dgiq dgiqVar) {
        dgij dgijVarC;
        dgij dgijVarC2;
        if (!dfpi.E() || (dgijVarC = dgqxVar.c("XGOOGLE")) == null || (dgijVarC2 = dgijVarC.c("InvalidConfigDetails")) == null) {
            return;
        }
        String strE = dgijVarC2.e("InvalidConfigReason");
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        try {
            Configuration.InvalidConfigReason invalidConfigReason = Configuration.InvalidConfigReason.INVALID_CONFIG_REASON_UNSPECIFIED;
            ((Configuration) dgiqVar).invalidConfigReason = (Configuration.InvalidConfigReason) Enum.valueOf(Configuration.InvalidConfigReason.class, strE);
        } catch (IllegalArgumentException unused) {
            dhja.r(b, "InvalidConfigReason is not a valid enum value: %s", strE);
            ((Configuration) dgiqVar).invalidConfigReason = Configuration.InvalidConfigReason.INVALID_CONFIG_REASON_UNSPECIFIED;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v8 */
    private static void j(dgiq dgiqVar, dgij dgijVar) throws dgqu {
        ?? r1;
        boolean z;
        ?? r15;
        String strE = dgijVar.e("message");
        if (strE == null) {
            throw new dgqu("message field cannot be null.", 3);
        }
        String strE2 = dgijVar.e(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_TITLE);
        if (strE2 == null) {
            throw new dgqu("title field cannot be null.", 3);
        }
        boolean z2 = false;
        boolean z3 = true;
        if (dgijVar.a("Reject_btn", 0) != 0) {
            r1 = 1;
        } else {
            r1 = 1;
            z3 = false;
        }
        if (dgijVar.a("Accept_btn", 0) != 0) {
            z = false;
            z2 = r1;
        } else {
            z = false;
        }
        if (z2 == z3) {
            ?? r152 = z ? 1 : 0;
            dhip dhipVar = b;
            Boolean boolValueOf = Boolean.valueOf(z2);
            Boolean boolValueOf2 = Boolean.valueOf(z3);
            Object[] objArr = new Object[4];
            objArr[r152] = strE;
            objArr[r1] = strE2;
            objArr[2] = boolValueOf;
            objArr[3] = boolValueOf2;
            dhja.d(dhipVar, "msg: %s, title: %s, accept: %s, reject: %s", objArr);
            ((Configuration) dgiqVar).mServerMessage = new ServerMessage(strE, strE2, z2, z3);
            return;
        }
        if (dgijVar.a("Settings_btn", z ? 1 : 0) != 0) {
            r15 = z ? 1 : 0;
            z = r1;
        } else {
            r15 = z ? 1 : 0;
        }
        dhip dhipVar2 = b;
        Boolean boolValueOf3 = Boolean.valueOf(z2);
        Boolean boolValueOf4 = Boolean.valueOf(z3);
        Boolean boolValueOf5 = Boolean.valueOf(z);
        Object[] objArr2 = new Object[5];
        objArr2[r15] = strE;
        objArr2[r1] = strE2;
        objArr2[2] = boolValueOf3;
        objArr2[3] = boolValueOf4;
        objArr2[4] = boolValueOf5;
        dhja.d(dhipVar2, "welcome msg: %s, title: %s, accept: %s, reject: %s, settings: %s", objArr2);
        ((Configuration) dgiqVar).welcomeMessage = new WelcomeMessage(strE, strE2, z2, z3, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static byte[] k(String str) {
        return eldz.f.g().k(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v59, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v60, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v65, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:398:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x08a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(InputStream inputStream, final dgiq dgiqVar, boolean z) throws XmlPullParserException, dgqu, IOException, NumberFormatException {
        int iA;
        String str;
        int i;
        dgij dgijVarC;
        int i2;
        int i3;
        byte[] bArrCopyOfRange;
        byte[] bArr;
        Optional optionalOf;
        int i4;
        boolean z2;
        String strE;
        dgij dgijVarC2;
        String strE2;
        boolean z3;
        dgij dgijVar;
        int i5;
        dgij dgijVarC3;
        String str2;
        boolean z4;
        dgqx dgqxVarF = f(inputStream);
        if (dgqxVarF.b.isEmpty()) {
            dhja.d(b, "provisioningDocument from input is Empty!!", new Object[0]);
            return;
        }
        dgij dgijVarC4 = dgqxVarF.c("VERS");
        dgqt.b(dgijVarC4, c);
        Configuration configuration = (Configuration) dgiqVar;
        configuration.mVersion = dgijVarC4.a(BusinessInfoDatabaseConstants.BusinessInfoMetadataTableConstants.Columns.VERSION, 0);
        if (((Boolean) a.a()).booleanValue()) {
            long jLongValue = ((Long) dfpi.t().a.ai.a()).longValue();
            iA = (int) jLongValue;
            if (jLongValue != iA) {
                throw new ArithmeticException();
            }
            configuration.mValiditySecs = iA;
        } else {
            iA = dgijVarC4.a("validity", 0);
            configuration.mValiditySecs = iA;
        }
        dhip dhipVar = b;
        dhja.d(dhipVar, "Set validity of the document returned to: %d", Integer.valueOf(iA));
        dgij dgijVarC5 = dgqxVarF.c("TOKEN");
        if (dgijVarC5 != null) {
            String strE3 = dgijVarC5.e("token");
            long jA = dgijVarC5.a("validity", 0);
            if (strE3 != null) {
                dgiqVar.K(new Configuration.Token(strE3, jA));
            }
        }
        if (dgqxVarF.c("VERS") != null && dgqxVarF.c(VCardConstants.PARAM_TYPE_MSG) == null && dgqxVarF.c("APPLICATION") == null) {
            dhja.d(dhipVar, "Parsed provisioning document of type VERS", new Object[0]);
            configuration.mType = 2;
            i(dgqxVarF, dgiqVar);
            return;
        }
        if (dgqxVarF.c("VERS") != null && dgqxVarF.c(VCardConstants.PARAM_TYPE_MSG) != null && dgqxVarF.c("APPLICATION") == null) {
            dhja.d(dhipVar, "Parsed provisioning document of type VERSMSG", new Object[0]);
            configuration.mType = 3;
            i(dgqxVarF, dgiqVar);
            dgij dgijVarC6 = dgqxVarF.c(VCardConstants.PARAM_TYPE_MSG);
            if (dgijVarC6 != null) {
                j(dgiqVar, dgijVarC6);
                return;
            }
            return;
        }
        dhja.d(dhipVar, "Parsed provisioning document of type FULL", new Object[0]);
        dgij dgijVarC7 = dgqxVarF.c(VCardConstants.PARAM_TYPE_MSG);
        if (dgijVarC7 != null) {
            j(dgiqVar, dgijVarC7);
        }
        dgij dgijVarD = d(dgqxVarF);
        if (dgijVarD == null) {
            throw new dgqu("RcsSettings cannot be null.", 1);
        }
        dgir dgirVarD = dgis.D();
        dgirVarD.t(z);
        dgij dgijVarD2 = dgqxVarF.d("AppId", "ap2001");
        if (dgijVarD2 == null) {
            dgijVarD2 = dgqxVarF.d("Name", "IMS Settings");
        }
        if (dgijVarD2 == null && !z) {
            throw new dgqu("ImsSettings cannot be null.", 1);
        }
        if (z) {
            str = "RcsSettings cannot be null.";
            i = 1;
        } else {
            dgijVarD2.getClass();
            dgij dgijVarC8 = dgijVarD2.c("APPAUTH");
            if (dgijVarC8 == null && (dgijVarC8 = dgqxVarF.c("APPAUTH")) == null) {
                throw new dgqu("APPAUTH cannot be null.", 1);
            }
            dgij dgijVar2 = dgijVarC8;
            String strE4 = dgijVarD2.e("Home_network_domain_name");
            if (strE4 == null) {
                throw new dgqu("Domain cannot be null", 3);
            }
            dgirVarD.f(strE4);
            dgij dgijVarC9 = dgijVarD2.c("LBO_P-CSCF_Address");
            if (dgijVarC9 == null) {
                throw new dgqu("Unable to find LBO_P-CSCF_Address characteristic ", 1);
            }
            dgij dgijVarC10 = dgijVarC9.c("LBO_P-CSCF_Addresses");
            String strE5 = dgijVarC10 != null ? dgijVarC10.e("Address1") : dgijVarC9.e("Address");
            if (TextUtils.isEmpty(strE5)) {
                throw new dgqu("Unable to find Address parameter in P-CSCF characteristic: ".concat(dgijVarC9.toString()), 3);
            }
            if (TextUtils.isEmpty(strE5)) {
                throw new dgqu("P-CSCF address must not be null", 3);
            }
            try {
                eomf eomfVarB = eomf.b(strE5);
                int i6 = eomfVarB.c() ? eomfVarB.b : -1;
                dgirVarD.k(eomfVarB.a);
                dgirVarD.l(i6);
                String strE6 = dgijVarD2.e("Private_User_Identity");
                if (strE6 == null) {
                    throw new dgqu("Private_User_Identity cannot be null.", 3);
                }
                dgirVarD.n(strE6);
                dgij dgijVarC11 = dgijVarD2.c("Public_user_identity_List");
                if (dgijVarC11 == null) {
                    throw new dgqu("Public_User_Identity_List cannot be null.", 1);
                }
                String strE7 = dgijVarC11.e("Public_user_Identity");
                if (strE7 == null || !strE7.isEmpty()) {
                    str2 = strE7;
                } else {
                    str2 = strE7;
                    dhja.r(dhipVar, "pre-UP public user identity is empty, but non-null", new Object[0]);
                }
                String strA = str2 != null ? str2 : dgqt.a(dgijVarC11.c("Public_user_identities"), "Public_user_Identity1");
                boolean zBooleanValue = ((Boolean) e.a()).booleanValue();
                if (zBooleanValue && strA.isEmpty()) {
                    z4 = zBooleanValue;
                    dhja.r(dhipVar, "parsed public user identity is empty", new Object[0]);
                } else {
                    z4 = zBooleanValue;
                }
                String strA2 = this.f.a(strA);
                if (z4 && strA2 == null) {
                    str = "RcsSettings cannot be null.";
                    dhja.r(dhipVar, "parsed username is null", new Object[0]);
                } else {
                    str = "RcsSettings cannot be null.";
                    if (z4 && strA2.isEmpty()) {
                        dhja.r(dhipVar, "parsed username is empty", new Object[0]);
                    } else if (z4 && !this.g.L(strA2)) {
                        dhja.r(dhipVar, "parsed username is not a valid E164 phone number", new Object[0]);
                    }
                }
                dgirVarD.r(strA);
                dgirVarD.z(strA2);
                dgirVarD.w(dgijVarD2.a("Timer_T1", 1500));
                dgirVarD.x(dgijVarD2.a("Timer_T2", 12000));
                dgirVarD.y(dgijVarD2.a("Timer_T4", 18000));
                dgirVarD.u(dgijVarD2.a("RegRetryBaseTime", 30));
                dgirVarD.v(dgijVarD2.a("RegRetryMaxTime", 3600));
                dgij dgijVarC12 = dgijVarD2.c("PhoneContext_List");
                if (dgijVarC12 != null) {
                    String strE8 = dgijVarC12.e("Public_User_Identity");
                    if (strE8 == null) {
                        strE8 = dgqt.a(dgijVarC12.c("PhoneContext_List"), "Public_User_Identity1");
                    }
                    dgirVarD.m(strE8);
                }
                String strE9 = dgijVar2.e("AuthType");
                if ("Digest".equalsIgnoreCase(strE9)) {
                    dgirVarD.e(strE9);
                    String strE10 = dgijVar2.e("Realm");
                    if (strE10 != null) {
                        dgirVarD.c(strE10);
                    }
                    String strE11 = dgijVar2.e("UserName");
                    if (strE11 != null) {
                        dgirVarD.d(strE11);
                    }
                    String strE12 = dgijVar2.e("UserPwd");
                    if (strE12 != null) {
                        dgirVarD.b(strE12);
                    }
                }
                dgij dgijVarC13 = dgijVarD.c(VCardConstants.PARAM_PHONE_EXTRA_TYPE_OTHER);
                dgij dgijVarC14 = dgijVarD2.c("Ext");
                if (dgijVarC13 == null || dgijVarC13.c("transportProto") == null) {
                    b(dgirVarD, dgijVarC14);
                } else {
                    b(dgirVarD, dgijVarC13);
                }
                i = 1;
            } catch (IllegalArgumentException e2) {
                throw new dgqu("Invalid P-CSCF address and port: ".concat(String.valueOf(strE5)), e2);
            }
        }
        dgirVarD.h(dgijVarD2 != null && dgijVarD2.a("Keep_Alive_Enabled", 0) == i);
        if (dgijVarD2 != null && (dgijVarC3 = dgijVarD2.c("Ext")) != null) {
            String strE13 = dgijVarC3.e("Q-value");
            float f = 0.0f;
            if (strE13 != null) {
                try {
                    f = Float.parseFloat(strE13);
                } catch (NumberFormatException unused) {
                }
            }
            dgirVarD.s(f);
            dgirVarD.j(ImsConfiguration.b(dgijVarC3.a("NatUrlFmt", 0)));
            dgirVarD.g(ImsConfiguration.b(dgijVarC3.a("IntUrlFmt", 0)));
        }
        dgis dgisVarA = dgirVarD.a();
        ImsConfiguration imsConfiguration = new ImsConfiguration();
        dgih dgihVar = (dgih) dgisVarA;
        imsConfiguration.e(dgihVar.a);
        imsConfiguration.c(dgihVar.b);
        imsConfiguration.d(dgihVar.c);
        imsConfiguration.i(dgihVar.d);
        imsConfiguration.g(dgihVar.e);
        imsConfiguration.h(dgihVar.f);
        imsConfiguration.mT1 = dgihVar.g;
        imsConfiguration.mT2 = dgihVar.h;
        imsConfiguration.mT4 = dgihVar.i;
        imsConfiguration.mPrivateIdentity = dgihVar.k;
        imsConfiguration.f(dgihVar.l, dgihVar.m);
        imsConfiguration.mDomain = dgihVar.n;
        imsConfiguration.mQ = dgihVar.o;
        imsConfiguration.mPcscfAddress = dgihVar.p;
        imsConfiguration.mPcsfPort = dgihVar.q;
        imsConfiguration.mKeepAlive = dgihVar.r;
        imsConfiguration.mPhoneContext = dgihVar.s;
        imsConfiguration.mAuthenticationScheme = dgihVar.t;
        imsConfiguration.mAuthDigestUsername = dgihVar.u;
        imsConfiguration.mAuthDigestPassword = dgihVar.v;
        imsConfiguration.mAuthDigestRealm = dgihVar.w;
        imsConfiguration.mRegRetryBaseTime = dgihVar.x;
        imsConfiguration.mRegRetryMaxTime = dgihVar.y;
        imsConfiguration.mNatUrlFmt = dgihVar.z;
        imsConfiguration.mIntUrlFmt = dgihVar.A;
        boolean z5 = dgihVar.B;
        imsConfiguration.rcsVolteSingleRegistration = z5;
        dgiqVar.D(imsConfiguration);
        dgij dgijVarD3 = d(dgqxVarF);
        if (dgijVarD3 == null) {
            throw new dgqu(str, 1);
        }
        if (z5) {
            g(dgijVarD3, dgiqVar);
            Iterator it = dgijVarD3.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    dgijVar = null;
                    break;
                }
                dgijVar = (dgij) it.next();
                if (ejuf.e(dgijVar.c, "MESSAGING") && dgijVar.c("Chat") != null) {
                    break;
                }
            }
            if (dgijVar != null) {
                InstantMessageConfiguration instantMessageConfiguration = new InstantMessageConfiguration();
                dgij dgijVarC15 = dgijVar.c("StandaloneMsg");
                if (dgijVarC15 == null) {
                    throw new dgqu("StandaloneMsg characteristic cannot be set to null.", 1);
                }
                instantMessageConfiguration.mExploderUri = dgijVarC15.e("exploder-uri");
                instantMessageConfiguration.mSwitchoverSize = dgijVarC15.a("SwitchoverSize", 1300);
                dgij dgijVarC16 = dgijVar.c("Chat");
                if (dgijVarC16 == null) {
                    throw new dgqu("Chat characteristic cannot be set to null.", 1);
                }
                instantMessageConfiguration.mMaxAdhocGroupSize = dgijVarC16.a("max_adhoc_group_size", Alert.DURATION_SHOW_INDEFINITELY);
                String strE14 = dgijVarC16.e("conf-fcty-uri");
                if (strE14 != null) {
                    instantMessageConfiguration.mConferenceFactoryUri = strE14;
                }
                instantMessageConfiguration.mAutoAccept = dgijVarC16.a("AutAccept", 0) == 1;
                instantMessageConfiguration.mAutoAcceptGroupChat = dgijVarC16.a("AutAcceptGroupChat", 1) == 1;
                instantMessageConfiguration.mTimerIdleSecs = dgijVarC16.a("TimerIdle", 120);
                int iA2 = dgijVarC16.a("MaxSize", Alert.DURATION_SHOW_INDEFINITELY);
                instantMessageConfiguration.mMaxSize1to1 = iA2;
                instantMessageConfiguration.mMaxSize1toM = iA2;
                instantMessageConfiguration.mChatRevokeTimer = dgijVarC16.a("ChatRevokeTimer", 0);
                instantMessageConfiguration.mReconnectGuardTimer = dgijVarC16.a("reconnectGuardTimer", 0);
                dgij dgijVarC17 = dgijVar.c("FileTransfer");
                if (dgijVarC17 == null) {
                    throw new dgqu("Chat characteristic cannot be set to null.", 1);
                }
                instantMessageConfiguration.mWarnSizeFileTransfer = dgijVarC17.a("ftWarnSize", 0) * 1024;
                instantMessageConfiguration.mMaxSizeFileTransfer = dgijVarC17.a("MaxSizeFileTr", 0) * 1024;
                instantMessageConfiguration.mFileTransferAutoAcceptSupported = dgijVarC17.a("ftAutAccept", 1) == 1;
                String strE15 = dgijVarC17.e("ftHTTPCSURI");
                if (strE15 != null) {
                    instantMessageConfiguration.mFtHttpContentServerUri = strE15;
                }
                String strE16 = dgijVarC17.e("ftHTTPCSUser");
                if (strE16 != null) {
                    instantMessageConfiguration.mFtHttpContentServerUser = strE16;
                }
                String strE17 = dgijVarC17.e("ftHTTPCSPwd");
                if (strE17 != null) {
                    instantMessageConfiguration.mFtHttpContentServerPassword = strE17;
                }
                instantMessageConfiguration.mDefaultSharingMethod = dgijVarC17.a("ftHTTPFallback", -1);
                instantMessageConfiguration.mMaxConcurrentSession = dgijVar.a("MaxConcurrentSession", -1);
                configuration.mInstantMessageConfiguration = instantMessageConfiguration;
                i5 = 1;
            } else {
                i5 = 1;
                h(dgijVarD3, dgiqVar);
            }
            configuration.mInstantMessageConfiguration.mMessageTech = i5;
        } else {
            h(dgijVarD3, dgiqVar);
            g(dgijVarD3, dgiqVar);
        }
        dgij dgijVarC18 = dgijVarD3.c("SERVICES");
        if (dgijVarC18 != null) {
            ServicesConfiguration servicesConfiguration = new ServicesConfiguration();
            int iA3 = dgijVarC18.a("ChatAuth", 0);
            servicesConfiguration.mChatAuth = iA3 == 1;
            servicesConfiguration.mFtAuth = dgijVarC18.a("ftAuth", 0) == 1;
            int iA4 = dgijVarC18.a("geolocPullAuth", 0);
            servicesConfiguration.mGeoLocPullAuth = iA4 != 1 ? iA4 != 2 ? iA4 != 3 ? iA4 != 4 ? 0 : 4 : 3 : 2 : 1;
            servicesConfiguration.mGeoLocPushAuth = dgijVarC18.a("geolocPushAuth", 0) == 1;
            servicesConfiguration.mGroupChatAuth = dgijVarC18.a("GroupChatAuth", iA3) == 1;
            servicesConfiguration.mPresenceProfile = dgijVarC18.a("presencePrfl", 0) == 1;
            servicesConfiguration.mStandaloneMsgAuth = dgijVarC18.a("standaloneMsgAuth", 0) == 1;
            servicesConfiguration.mCallComposerAuth = dgijVarC18.a("composerAuth", 0) == 1;
            servicesConfiguration.mSharedMapAuth = dgijVarC18.a("sharedMapAuth", 0) == 1;
            servicesConfiguration.mSharedSketchAuth = dgijVarC18.a("sharedSketchAuth", 0) == 1;
            servicesConfiguration.mPostCallAuth = dgijVarC18.a("postcallAuth", 0) == 1;
            servicesConfiguration.mVideoShareAuth = dgijVarC18.a("vsAuth", 0);
            configuration.mServicesConfiguration = servicesConfiguration;
        }
        dgij dgijVarC19 = dgijVarD3.c("PRESENCE");
        if (dgijVarC19 != null) {
            PresenceConfiguration presenceConfiguration = new PresenceConfiguration();
            if (dgijVarC19.f("usePresence")) {
                z3 = true;
                if (dgijVarC19.a("usePresence", 0) != 1) {
                    z3 = false;
                }
            } else {
                z3 = dgijVarC19.f("AvailabilityAuth") && dgijVarC19.a("AvailabilityAuth", 0) == 1;
            }
            presenceConfiguration.mUsePresence = z3;
            configuration.mPresenceConfiguration = presenceConfiguration;
        }
        dgij dgijVarC20 = dgijVarD3.c("MESSAGING");
        if (dgijVarC20 != null) {
            ChatbotConfiguration chatbotConfiguration = new ChatbotConfiguration();
            dgij dgijVarC21 = dgijVarC20.c("Chatbot");
            if (dgijVarC21 != null) {
                chatbotConfiguration.chatbotDirectoryUrl = dgijVarC21.e("ChatbotDirectorySite");
                String strE18 = dgijVarC21.e("BotinfoFQDNRoot");
                if (!TextUtils.isEmpty(strE18)) {
                    chatbotConfiguration.botInfoDomain = strE18;
                }
            }
            configuration.mChatbotConfiguration = chatbotConfiguration;
        }
        dgij dgijVarC22 = c(dgijVarD3);
        dgij dgijVarC23 = dgijVarC22 == null ? null : dgijVarC22.c("Messaging");
        if (dgijVarC23 != null) {
            InstantMessageConfiguration instantMessageConfiguration2 = configuration.mInstantMessageConfiguration;
            instantMessageConfiguration2.mFtHttpCapAlwaysOn = dgijVarC23.a("ftHTTPCapAlwaysOn", 0) == 1;
            instantMessageConfiguration2.mDeliveryReportTimeout = dgijVarC23.a("deliveryTimeout", 300);
            int iA5 = dgijVarC23.a("reconnectGuardTimer", 0);
            if (iA5 != 0) {
                instantMessageConfiguration2.mReconnectGuardTimer = iA5;
            }
        }
        dgij dgijVarC24 = dgijVarD3.c("XDMS");
        if (dgijVarC24 != null) {
            XdmsConfiguration xdmsConfiguration = new XdmsConfiguration();
            String strE19 = dgijVarC24.e("XCAPRootURI");
            if (strE19 != null) {
                xdmsConfiguration.mRoot = strE19;
            }
            String strE20 = dgijVarC24.e("XCAPAuthenticationUserName");
            if (strE20 != null) {
                xdmsConfiguration.mAuthUserName = strE20;
            }
            String strE21 = dgijVarC24.e("XCAPAuthenticationSecret");
            if (strE21 != null) {
                xdmsConfiguration.mAuthSecret = strE21;
            }
            configuration.mXdmsConfiguration = xdmsConfiguration;
        }
        dgij dgijVarC25 = dgijVarD3.c("clientControl");
        if (dgijVarC25 != null) {
            InstantMessageConfiguration instantMessageConfiguration3 = configuration.mInstantMessageConfiguration;
            int iA6 = dgijVarC25.a("reconnectGuardTimer", 0);
            if (iA6 != 0) {
                instantMessageConfiguration3.mReconnectGuardTimer = iA6;
            }
        }
        if (dgqxVarF.d("Name", "JIBERCS") != null) {
            configuration.mMediaConfiguration = new MediaConfiguration();
        }
        dgij dgijVarD4 = dgqxVarF.d("Name", "IMS Settings");
        dgij dgijVarC26 = (dgijVarD4 == null || (dgijVarC = dgijVarD4.c("Ext")) == null) ? null : dgijVarC.c("SecondaryDevicePar");
        if (dgijVarC26 != null) {
            configuration.mSecondaryDeviceConfiguration = new SecondaryDeviceConfiguration(dgijVarC26);
        }
        dgij dgijVarC27 = c(dgijVarD3);
        dgij dgijVarE = dgijVarC27 == null ? null : e(dgijVarC27);
        if (dgijVarE == null) {
            dgijVarE = e(dgijVarD3);
        }
        if (dgijVarE != null) {
            UserExperienceConfiguration userExperienceConfiguration = new UserExperienceConfiguration();
            userExperienceConfiguration.breakoutCallLabel = dgijVarE.e("breakoutIPCallLabel");
            userExperienceConfiguration.mAlwaysShowBreakoutCallButton = dgijVarE.a("e2eVoiceCapabilityHandling", 0) == 1;
            userExperienceConfiguration.mFullyIntegratedMessagingSupported = dgijVarE.a("messagingUX", 0) == 1;
            userExperienceConfiguration.ipCallLabel = dgijVarE.e("e2eIPCallLabel");
            userExperienceConfiguration.mOneButtonVideoCall = dgijVarE.a("oneButtonVideoCall", 0) == 1;
            userExperienceConfiguration.mMessageFallbackDefault = dgijVarE.a("msgFBDefault", 0);
            userExperienceConfiguration.mFileTransferFallbackDefault = dgijVarE.a("ftFBDefault", 0);
            userExperienceConfiguration.mUserAliasAuth = dgijVarE.a("userAliasAuth", 1) == 1;
            configuration.mUserExperienceConfig = userExperienceConfiguration;
        }
        dgij dgijVarC28 = dgqxVarF.c(VCardConstants.PARAM_PHONE_EXTRA_TYPE_OTHER);
        if (dgijVarC28 != null) {
            configuration.mDeviceId = dgijVarC28.e("deviceID");
            String strE22 = dgijVarC28.e("endUserConfReqId");
            if (strE22 != null) {
                configuration.mConfirmationConfiguration.mConfirmationServiceIdentity = strE22;
            }
        }
        dgij dgijVarC29 = dgqxVarF.c("XGOOGLE");
        if (dgijVarC29 != null) {
            dgij dgijVarC30 = dgijVarC29.c("ReducedFraming");
            if (dgijVarC30 != null && (strE2 = dgijVarC30.e("AuthToken")) != null && !strE2.isEmpty()) {
                configuration.mTachyonAuthToken = strE2;
            }
            dgij dgijVarC31 = dgijVarC29.c("VerifiedSms");
            if (dgijVarC31 != null) {
                String strE23 = dgijVarC31.e("Token");
                if (!TextUtils.isEmpty(strE23)) {
                    configuration.mVerifiedSmsToken = strE23;
                }
            }
            if (dfpm.d() && (dgijVarC2 = dgijVarC29.c("ConfigBindings")) != null) {
                String strE24 = dgijVarC2.e("IccidList");
                dhja.d(b, "iccid binding: %s", dhiz.SIM_ICCID.c(strE24));
                if (!TextUtils.isEmpty(strE24)) {
                    configuration.iccids = strE24;
                }
            }
            dgij dgijVarC32 = dgijVarC29.c("Tachygram");
            if (dgijVarC32 != null) {
                i4 = 0;
                if (dgijVarC32.a("Enabled", 0) == 1) {
                    z2 = 1;
                }
                configuration.tachygramEnabled = z2;
                if (z2 == 0) {
                    dhja.q("Tachygram disabled in RCS config", new Object[i4]);
                }
                strE = dgijVarC29.e("ImUrl");
                if (!TextUtils.isEmpty(strE)) {
                    configuration.tachyonUrl = strE;
                }
                i(dgqxVarF, dgiqVar);
            } else {
                i4 = 0;
            }
            z2 = i4;
            configuration.tachygramEnabled = z2;
            if (z2 == 0) {
            }
            strE = dgijVarC29.e("ImUrl");
            if (!TextUtils.isEmpty(strE)) {
            }
            i(dgqxVarF, dgiqVar);
        }
        if (((dflr) this.h.b()).a() && dgijVarC20 != null && dgijVarC29 != null) {
            String strE25 = dgijVarC20.e("signedEncryptionIdentityProof");
            if (strE25 == null) {
                dhja.l(b, "MLS signed identity proof is not present in the configuration", new Object[0]);
                optionalOf = Optional.empty();
            } else {
                byte[] bArrK = k(strE25);
                long j = ByteBuffer.wrap(bArrK, 0, 8).getLong();
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrK);
                byteBufferWrap.position(8);
                int i7 = byteBufferWrap.get() >>> 6;
                byteBufferWrap.position(8);
                int i8 = i7 & 3;
                if (i8 == 0) {
                    i2 = byteBufferWrap.get() & 63;
                } else if (i8 == 1) {
                    i2 = byteBufferWrap.getChar() & 16383;
                } else if (i8 != 2) {
                    i3 = 0;
                    bArrCopyOfRange = new byte[0];
                    bArr = bArrCopyOfRange;
                    if (bArr.length != 0) {
                        dhja.h(b, "Error parsing SignedEncryptionIdentityProofTBS", new Object[i3]);
                        optionalOf = Optional.empty();
                    } else {
                        String strE26 = dgijVarC29.e("kdsUrl");
                        if (strE26 == null) {
                            dhja.l(b, "KDS URL not present in the configuration", new Object[i3]);
                            optionalOf = Optional.empty();
                        } else {
                            String strE27 = dgijVarC20.e("acsPublicIdentityKey");
                            optionalOf = Optional.of(new MlsConfiguration(strE25, bArr, strE27 != null ? new String(k(strE27), StandardCharsets.UTF_8) : strE27, j, strE26));
                        }
                    }
                } else {
                    i2 = byteBufferWrap.getInt() & 1073741823;
                }
                int length = bArrK.length;
                if (length - byteBufferWrap.position() != i2) {
                    i3 = 0;
                    dhja.h(b, "Data length indicator for signed identity proof and actual data length don't match.", new Object[0]);
                } else {
                    i3 = 0;
                }
                bArrCopyOfRange = Arrays.copyOfRange(bArrK, byteBufferWrap.position(), length);
                bArr = bArrCopyOfRange;
                if (bArr.length != 0) {
                }
            }
            optionalOf.ifPresent(new Consumer() { // from class: dgqv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    ((Configuration) dgiqVar).mlsConfiguration = (MlsConfiguration) obj;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        configuration.mType = 1;
    }
}
