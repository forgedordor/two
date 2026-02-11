package com.google.android.ims.rcsservice.chatsession.message;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.android.vcard.VCardConstants;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;
import defpackage.dflx;
import defpackage.dfny;
import defpackage.dfod;
import defpackage.dhip;
import defpackage.dhja;
import defpackage.esyg;
import defpackage.esyh;
import defpackage.esyi;
import defpackage.esyj;
import defpackage.esyl;
import defpackage.esym;
import defpackage.esyp;
import java.lang.reflect.Type;
import java.util.HashMap;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class ConversationSuggestionDeserializer implements esyi<ConversationSuggestion> {
    public static final dfny<Boolean> DESERIALIZE_FALLBACK_URLS = dfod.a(148616363);
    private static final dhip TAG = new dhip("ConversationSuggestionDeserializer");
    private String postBackData;
    private HashMap<String, String> properties;
    private int suggestionType;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void deserializeComposeTextDraftMessage(esym esymVar) {
        deserializeProperty(esymVar, ConversationSuggestion.SUGGESTION_PROPERTY_TEXT, ConversationSuggestion.SUGGESTION_PROPERTY_COMPOSE_ACTION_DRAFT_TEXT);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean deserializeCreateCalendarEvent(esym esymVar) {
        esym esymVarD = esymVar.d("createCalendarEvent");
        if (esymVarD == null) {
            dhja.d(TAG, "Unable to deserialize create calendar event action: null event", new Object[0]);
            return false;
        }
        String strDeserializeProperty = deserializeProperty(esymVarD, "startTime", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME);
        String strDeserializeProperty2 = deserializeProperty(esymVarD, "endTime", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME);
        String strDeserializeProperty3 = deserializeProperty(esymVarD, ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_TITLE, ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_TITLE);
        deserializeProperty(esymVarD, "description", "description");
        deserializeFallbackUrl(esymVarD);
        if (!TextUtils.isEmpty(strDeserializeProperty) && !TextUtils.isEmpty(strDeserializeProperty2) && !TextUtils.isEmpty(strDeserializeProperty3)) {
            return true;
        }
        dhja.d(TAG, "Unable to deserialize create calendar action: invalid properties; startTime: %s, endTime: %s, title: %s", strDeserializeProperty, strDeserializeProperty2, strDeserializeProperty3);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean deserializeFallbackUrl(esym esymVar) {
        if (!((Boolean) DESERIALIZE_FALLBACK_URLS.a()).booleanValue()) {
            return false;
        }
        String strDeserializePropertyWithoutSaving = deserializePropertyWithoutSaving(esymVar, ConversationSuggestion.SUGGESTION_PROPERTY_FALLBACK_URL);
        if (TextUtils.isEmpty(strDeserializePropertyWithoutSaving)) {
            dhja.d(TAG, "Unable to deserialize fallback url: empty url", new Object[0]);
            return false;
        }
        Uri uri = Uri.parse(strDeserializePropertyWithoutSaving);
        if (uri == null) {
            dhja.d(TAG, "Unable to deserialize fallback url: null uri", new Object[0]);
            return false;
        }
        if (!URLUtil.isNetworkUrl(strDeserializePropertyWithoutSaving) || TextUtils.isEmpty(uri.getHost())) {
            dhja.d(TAG, "Unable to deserialize fallback url: invalid url: %s", strDeserializePropertyWithoutSaving);
            return false;
        }
        dhja.d(TAG, "Valid fallback url: %s", strDeserializePropertyWithoutSaving);
        savePropertyInPropertyMap(ConversationSuggestion.SUGGESTION_PROPERTY_FALLBACK_URL, strDeserializePropertyWithoutSaving);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean deserializeLocation(esym esymVar) {
        esym esymVarD = esymVar.d("location");
        if (esymVarD == null) {
            dhja.d(TAG, "Unable to deserialize location action: null location", new Object[0]);
            return false;
        }
        String strDeserializeProperty = deserializeProperty(esymVarD, "latitude", ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LAT);
        String strDeserializeProperty2 = deserializeProperty(esymVarD, "longitude", ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LONG);
        String strDeserializeProperty3 = deserializeProperty(esymVarD, ConversationSuggestion.SUGGESTION_PROPERTY_MAP_QUERY, ConversationSuggestion.SUGGESTION_PROPERTY_MAP_QUERY);
        deserializeProperty(esymVarD, ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL, ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL);
        deserializeFallbackUrl(esymVar);
        if ((!TextUtils.isEmpty(strDeserializeProperty) && !TextUtils.isEmpty(strDeserializeProperty2)) || !TextUtils.isEmpty(strDeserializeProperty3)) {
            return true;
        }
        dhja.d(TAG, "Unable to deserialize location action: invalid properties; latitude: %s, longitude: %s, query: %s", strDeserializeProperty, strDeserializeProperty2, strDeserializeProperty3);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean deserializePhoneNumber(esym esymVar) {
        esym esymVarD = esymVar.d("dialPhoneNumber");
        if (esymVarD == null) {
            dhja.d(TAG, "Unable to deserialize phone action: null dialPhoneNumber", new Object[0]);
            return false;
        }
        if (TextUtils.isEmpty(deserializeProperty(esymVarD, ConversationSuggestion.SUGGESTION_PROPERTY_PHONE_NUMBER, ConversationSuggestion.SUGGESTION_PROPERTY_PHONE_NUMBER))) {
            dhja.d(TAG, "Unable to deserialize phone action: empty phoneNumber", new Object[0]);
            return false;
        }
        deserializeFallbackUrl(esymVarD);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean deserializePhoneNumberForComposeAction(esym esymVar) {
        return !TextUtils.isEmpty(deserializeProperty(esymVar, ConversationSuggestion.SUGGESTION_PROPERTY_PHONE_NUMBER, ConversationSuggestion.SUGGESTION_PROPERTY_PHONE_NUMBER));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private String deserializeProperty(esym esymVar, String str, String str2) {
        String strDeserializePropertyWithoutSaving = deserializePropertyWithoutSaving(esymVar, str);
        if (strDeserializePropertyWithoutSaving != null) {
            savePropertyInPropertyMap(str2, strDeserializePropertyWithoutSaving);
        }
        return strDeserializePropertyWithoutSaving;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String deserializePropertyWithoutSaving(esym esymVar, String str) {
        esyj esyjVar;
        if (esymVar == null || (esyjVar = (esyj) esymVar.a.get(str)) == null || (esyjVar instanceof esyl)) {
            return null;
        }
        return esyjVar instanceof esym ? esyjVar.c().toString() : esyjVar instanceof esyg ? esyjVar.b().toString() : esyjVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void deserializeSuggestedAction(esym esymVar) {
        esym esymVarD;
        esym esymVarD2;
        int i;
        String strDeserializeDisplayText = deserializeDisplayText(esymVar);
        String strDeserializePostBackData = deserializePostBackData(esymVar);
        if (TextUtils.isEmpty(strDeserializeDisplayText)) {
            dhja.d(TAG, "Unable to deserialize suggested action: empty display text", new Object[0]);
            return;
        }
        this.postBackData = strDeserializePostBackData;
        this.properties.put(ConversationSuggestion.SUGGESTION_PROPERTY_TEXT, strDeserializeDisplayText);
        esym esymVarD3 = esymVar.d("urlAction");
        if (esymVarD3 != null) {
            dhip dhipVar = TAG;
            dhja.l(dhipVar, " EnableWebviewStaticBridge flag is : %s", Boolean.valueOf(dflx.a()));
            if (dflx.a()) {
                if (validateAndDeserializeOpenUrlAction(esymVarD3)) {
                    dhja.l(dhipVar, " Valid open url action with suggestionType: %s", Integer.valueOf(this.suggestionType));
                    return;
                }
                return;
            } else {
                if (deserializeWebUri(esymVarD3)) {
                    this.suggestionType = 1;
                    return;
                }
                return;
            }
        }
        esym esymVarD4 = esymVar.d("dialerAction");
        if (esymVarD4 == null || !deserializePhoneNumber(esymVarD4)) {
            esym esymVarD5 = esymVar.d("mapAction");
            if (esymVarD5 == null) {
                esymVarD = esymVar.d("calendarAction");
                if (esymVarD != null || !deserializeCreateCalendarEvent(esymVarD)) {
                    esymVarD2 = esymVar.d("composeAction");
                    if (esymVarD2 == null) {
                        esym esymVarD6 = esymVarD2.d("composeTextMessage");
                        if (esymVarD6 != null && deserializePhoneNumberForComposeAction(esymVarD6)) {
                            deserializeComposeTextDraftMessage(esymVarD6);
                            this.suggestionType = 8;
                            return;
                        }
                        esym esymVarD7 = esymVarD2.d("composeRecordingMessage");
                        if (esymVarD7 == null || !deserializePhoneNumberForComposeAction(esymVarD7)) {
                            return;
                        }
                        this.suggestionType = determineComposeRecordingSuggestionType(esymVarD7);
                        return;
                    }
                    return;
                }
                i = 4;
            } else {
                esym esymVarD8 = esymVarD5.d("showLocation");
                if (esymVarD8 == null || !deserializeLocation(esymVarD8)) {
                    esym esymVarD9 = esymVarD5.d("requestLocationPush");
                    if (esymVarD9 != null) {
                        deserializeFallbackUrl(esymVarD9);
                        this.suggestionType = 5;
                        return;
                    }
                    esymVarD = esymVar.d("calendarAction");
                    if (esymVarD != null) {
                    }
                    esymVarD2 = esymVar.d("composeAction");
                    if (esymVarD2 == null) {
                    }
                } else {
                    i = 3;
                }
            }
        } else {
            i = 2;
        }
        this.suggestionType = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void deserializeSuggestedReply(esym esymVar) {
        String strDeserializeDisplayText = deserializeDisplayText(esymVar);
        String strDeserializePostBackData = deserializePostBackData(esymVar);
        if (TextUtils.isEmpty(strDeserializeDisplayText)) {
            dhja.d(TAG, "Unable to deserialize suggested reply: empty display text", new Object[0]);
            return;
        }
        this.suggestionType = 0;
        this.postBackData = strDeserializePostBackData;
        this.properties.put(ConversationSuggestion.SUGGESTION_PROPERTY_TEXT, strDeserializeDisplayText);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean deserializeWebUri(esym esymVar) {
        esym esymVarD = esymVar.d("openUrl");
        if (esymVarD == null) {
            dhja.c("Unable to deserialize web action: null openUrl", new Object[0]);
            return false;
        }
        String strDeserializeProperty = deserializeProperty(esymVarD, "url", ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI);
        if (TextUtils.isEmpty(strDeserializeProperty)) {
            dhja.c("Unable to deserialize web action: empty url", new Object[0]);
            return false;
        }
        Uri uri = Uri.parse(strDeserializeProperty);
        if (uri == null) {
            dhja.c("Unable to deserialize web action: null uri", new Object[0]);
            return false;
        }
        if (URLUtil.isNetworkUrl(strDeserializeProperty)) {
            if (!TextUtils.isEmpty(uri.getHost())) {
                dhja.c("Valid web url: %s", strDeserializeProperty);
                return true;
            }
        } else if (!TextUtils.isEmpty(uri.getScheme()) && !URLUtil.isContentUrl(strDeserializeProperty) && !URLUtil.isFileUrl(strDeserializeProperty)) {
            dhja.c("Valid intent url: %s", strDeserializeProperty);
            return true;
        }
        dhja.c("Unable to deserialize web action: invalid url: %s", strDeserializeProperty);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private int determineComposeRecordingSuggestionType(esym esymVar) {
        String strDeserializeProperty = deserializeProperty(esymVar, BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, ConversationSuggestion.SUGGESTION_PROPERTY_COMPOSE_ACTION_RECORDING_TYPE);
        if (strDeserializeProperty == null) {
            return -1;
        }
        if (strDeserializeProperty.equals("AUDIO")) {
            return 9;
        }
        return strDeserializeProperty.equals(VCardConstants.PARAM_TYPE_VIDEO) ? 10 : -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void savePropertyInPropertyMap(String str, String str2) {
        HashMap<String, String> map = this.properties;
        if (map != null) {
            map.put(str, str2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean validateAndDeserializeOpenUrlAction(esym esymVar) {
        char c;
        esym esymVarD = esymVar.d("openUrl");
        if (esymVarD == null) {
            dhja.d(TAG, "Unable to deserialize web action: null openUrl", new Object[0]);
            return false;
        }
        String strDeserializeProperty = deserializeProperty(esymVarD, "url", ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI);
        if (TextUtils.isEmpty(strDeserializeProperty)) {
            dhja.d(TAG, "Unable to deserialize web action: empty url", new Object[0]);
            return false;
        }
        Uri uri = Uri.parse(strDeserializeProperty);
        if (uri == null) {
            dhja.d(TAG, "Unable to deserialize web action: null uri", new Object[0]);
            return false;
        }
        if (URLUtil.isNetworkUrl(strDeserializeProperty)) {
            if (TextUtils.isEmpty(uri.getHost())) {
                dhja.d(TAG, "Invalid empty web url host: %s", strDeserializeProperty);
                return false;
            }
        } else {
            if (TextUtils.isEmpty(uri.getScheme())) {
                dhja.d(TAG, "Invalid empty web url scheme: %s", strDeserializeProperty);
                return false;
            }
            if (URLUtil.isContentUrl(strDeserializeProperty) || URLUtil.isFileUrl(strDeserializeProperty)) {
                dhja.d(TAG, "Invalid file or content url: %s", strDeserializeProperty);
                return false;
            }
        }
        String strDeserializeProperty2 = deserializeProperty(esymVarD, "application", ConversationSuggestion.SUGGESTION_PROPERTY_OPEN_URL_APPLICATION);
        if (TextUtils.isEmpty(strDeserializeProperty2)) {
            dhja.d(TAG, "Unable to deserialize open url action application: empty application %s", strDeserializeProperty2);
            return false;
        }
        int iHashCode = strDeserializeProperty2.hashCode();
        if (iHashCode != 150940456) {
            c = (iHashCode == 1224424441 && strDeserializeProperty2.equals("webview")) ? (char) 0 : (char) 65535;
        } else if (strDeserializeProperty2.equals("browser")) {
            c = 1;
        }
        if (c == 0) {
            this.suggestionType = 11;
        } else {
            if (c != 1) {
                dhja.d(TAG, "Unable to deserialize open url action application: invalid application %s", strDeserializeProperty2);
                return false;
            }
            this.suggestionType = 1;
        }
        String strDeserializeProperty3 = deserializeProperty(esymVarD, "viewMode", ConversationSuggestion.SUGGESTION_PROPERTY_OPEN_URL_VIEW_MODE);
        if (!TextUtils.isEmpty(strDeserializeProperty3) && !strDeserializeProperty3.equals("full") && !strDeserializeProperty3.equals("half") && !strDeserializeProperty3.equals("tall")) {
            dhja.d(TAG, "Unable to deserialize open url action view mode: invalid view mode %s", strDeserializeProperty3);
        }
        dhja.d(TAG, "Able to deserialize open url action:  url: %s,  application type: %s,  optional view mode: %s,  optional description: %s", strDeserializeProperty, strDeserializeProperty2, strDeserializeProperty3, deserializeProperty(esymVarD, "description", ConversationSuggestion.SUGGESTION_PROPERTY_OPEN_URL_DESCRIPTION));
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(Lesyj;Ljava/lang/reflect/Type;Lesyh;)Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.esyi
    public ConversationSuggestion deserialize(esyj esyjVar, Type type, esyh esyhVar) {
        esym esymVarC = esyjVar.c();
        this.suggestionType = -1;
        this.postBackData = null;
        this.properties = new HashMap<>();
        esym esymVarD = esymVarC.d("reply");
        if (esymVarD != null) {
            deserializeSuggestedReply(esymVarD);
        } else {
            esym esymVarD2 = esymVarC.d(GroupManagementRequest.ACTION_TAG);
            if (esymVarD2 != null) {
                deserializeSuggestedAction(esymVarD2);
            }
        }
        int i = this.suggestionType;
        if (i != -1) {
            return ConversationSuggestion.createRbmConversationSuggestion(i, this.properties, this.postBackData, (String) null, (String) null, (String) null);
        }
        dhja.q("Ignoring malformed suggestion.", new Object[0]);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String deserializeDisplayText(esym esymVar) {
        return deserializeProperty(esymVar, ConversationSuggestion.SUGGESTION_PROPERTY_DISPLAY_TEXT, ConversationSuggestion.SUGGESTION_PROPERTY_DISPLAY_TEXT);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String deserializePostBackData(esym esymVar) {
        esyp esypVar;
        esym esymVarD = esymVar.d("postback");
        if (esymVarD == null || (esypVar = (esyp) esymVarD.a.get(GroupManagementRequest.DATA_TAG)) == null || !(esypVar.a instanceof String) || TextUtils.isEmpty(esypVar.a())) {
            return null;
        }
        return esypVar.a();
    }
}
