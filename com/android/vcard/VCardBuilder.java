package com.android.vcard;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.android.vcard.VCardUtils;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;
import defpackage.a;
import defpackage.ejuf;
import defpackage.qyc;
import j$.util.DesugarCollections;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public class VCardBuilder {
    public static final int DEFAULT_EMAIL_TYPE = 3;
    public static final int DEFAULT_PHONE_TYPE = 1;
    public static final int DEFAULT_POSTAL_TYPE = 1;
    private static final String LOG_TAG = "vCard";
    private static final String SHIFT_JIS = "SHIFT_JIS";
    private static final String VCARD_DATA_PUBLIC = "PUBLIC";
    private static final String VCARD_DATA_SEPARATOR = ":";
    private static final String VCARD_DATA_VCARD = "VCARD";
    public static final String VCARD_END_OF_LINE = "\r\n";
    private static final String VCARD_ITEM_SEPARATOR = ";";
    private static final String VCARD_PARAM_ENCODING_BASE64_AS_B = "ENCODING=B";
    private static final String VCARD_PARAM_ENCODING_BASE64_V21 = "ENCODING=BASE64";
    private static final String VCARD_PARAM_ENCODING_QP = "ENCODING=QUOTED-PRINTABLE";
    private static final String VCARD_PARAM_EQUAL = "=";
    private static final String VCARD_PARAM_SEPARATOR = ";";
    private static final String VCARD_WS = " ";
    private static final Set<String> sAllowedAndroidPropertySet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList("vnd.android.cursor.item/nickname", "vnd.android.cursor.item/contact_event", "vnd.android.cursor.item/relation")));
    private static final Map<Integer, Integer> sPostalTypePriorityMap;
    private final boolean mAppendTypeParamName;
    private StringBuilder mBuilder;
    private final String mCharset;
    private boolean mEndAppended;
    private final boolean mIsDoCoMo;
    private final boolean mIsJapaneseMobilePhone;
    private final boolean mIsV30OrV40;
    private final boolean mNeedsToConvertPhoneticString;
    private final boolean mOnlyOneNoteFieldIsAvailable;
    private final boolean mRefrainsQPToNameProperties;
    private final boolean mShouldAppendCharsetParam;
    private final boolean mShouldUseQuotedPrintable;
    private final boolean mUsesAndroidProperty;
    private final boolean mUsesDefactProperty;
    private final String mVCardCharsetParameter;
    private final int mVCardType;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        HashMap map = new HashMap();
        sPostalTypePriorityMap = map;
        map.put(1, 0);
        map.put(2, 1);
        map.put(3, 2);
        map.put(0, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardBuilder(int i) {
        this(i, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private VCardBuilder appendNamePropertiesV40(List<ContentValues> list) throws UnsupportedEncodingException {
        String str;
        if (this.mIsDoCoMo || this.mNeedsToConvertPhoneticString) {
            Log.w("vCard", "Invalid flag is used in vCard 4.0 construction. Ignored.");
        }
        if (list == null || list.isEmpty()) {
            appendLine(VCardConstants.PROPERTY_FN, "");
            return this;
        }
        ContentValues primaryContentValueWithStructuredName = getPrimaryContentValueWithStructuredName(list);
        String asString = primaryContentValueWithStructuredName.getAsString("data3");
        String asString2 = primaryContentValueWithStructuredName.getAsString("data5");
        String asString3 = primaryContentValueWithStructuredName.getAsString("data2");
        String asString4 = primaryContentValueWithStructuredName.getAsString("data4");
        String asString5 = primaryContentValueWithStructuredName.getAsString("data6");
        String asString6 = primaryContentValueWithStructuredName.getAsString("data1");
        if (!TextUtils.isEmpty(asString) || !TextUtils.isEmpty(asString3) || !TextUtils.isEmpty(asString2) || !TextUtils.isEmpty(asString4) || !TextUtils.isEmpty(asString5)) {
            str = asString;
        } else {
            if (TextUtils.isEmpty(asString6)) {
                appendLine(VCardConstants.PROPERTY_FN, "");
                return this;
            }
            str = asString6;
        }
        String asString7 = primaryContentValueWithStructuredName.getAsString("data9");
        String asString8 = primaryContentValueWithStructuredName.getAsString("data8");
        String asString9 = primaryContentValueWithStructuredName.getAsString("data7");
        String strEscapeCharacters = escapeCharacters(str);
        String strEscapeCharacters2 = escapeCharacters(asString3);
        String strEscapeCharacters3 = escapeCharacters(asString2);
        String str2 = str;
        String strEscapeCharacters4 = escapeCharacters(asString4);
        String strEscapeCharacters5 = escapeCharacters(asString5);
        this.mBuilder.append(VCardConstants.PROPERTY_N);
        if (!TextUtils.isEmpty(asString7) || !TextUtils.isEmpty(asString8) || !TextUtils.isEmpty(asString9)) {
            this.mBuilder.append(";");
            String str3 = escapeCharacters(asString7) + ";" + escapeCharacters(asString9) + ";" + escapeCharacters(asString8);
            StringBuilder sb = this.mBuilder;
            sb.append("SORT-AS=");
            sb.append(VCardUtils.toStringAsV40ParamValue(str3));
        }
        this.mBuilder.append(VCARD_DATA_SEPARATOR);
        this.mBuilder.append(strEscapeCharacters);
        this.mBuilder.append(";");
        this.mBuilder.append(strEscapeCharacters2);
        this.mBuilder.append(";");
        this.mBuilder.append(strEscapeCharacters3);
        this.mBuilder.append(";");
        this.mBuilder.append(strEscapeCharacters4);
        this.mBuilder.append(";");
        this.mBuilder.append(strEscapeCharacters5);
        this.mBuilder.append(VCARD_END_OF_LINE);
        if (TextUtils.isEmpty(asString6)) {
            Log.w("vCard", "DISPLAY_NAME is empty.");
            appendLine(VCardConstants.PROPERTY_FN, escapeCharacters(VCardUtils.constructNameFromElements(VCardConfig.getNameOrderType(this.mVCardType), str2, asString2, asString3, asString4, asString5)));
        } else {
            String strEscapeCharacters6 = escapeCharacters(asString6);
            this.mBuilder.append(VCardConstants.PROPERTY_FN);
            this.mBuilder.append(VCARD_DATA_SEPARATOR);
            this.mBuilder.append(strEscapeCharacters6);
            this.mBuilder.append(VCARD_END_OF_LINE);
        }
        appendPhoneticNameFields(primaryContentValueWithStructuredName);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void appendPhoneticNameFields(ContentValues contentValues) throws UnsupportedEncodingException {
        String strEscapeCharacters;
        String strEscapeCharacters2;
        String strEscapeCharacters3;
        boolean z;
        boolean z2 = this.mNeedsToConvertPhoneticString;
        String asString = contentValues.getAsString("data9");
        String asString2 = contentValues.getAsString("data8");
        String asString3 = contentValues.getAsString("data7");
        if (z2) {
            asString = VCardUtils.toHalfWidthString(asString);
            asString2 = VCardUtils.toHalfWidthString(asString2);
            asString3 = VCardUtils.toHalfWidthString(asString3);
        }
        if (TextUtils.isEmpty(asString) && TextUtils.isEmpty(asString2) && TextUtils.isEmpty(asString3)) {
            if (this.mIsDoCoMo) {
                this.mBuilder.append(VCardConstants.PROPERTY_SOUND);
                this.mBuilder.append(";");
                this.mBuilder.append("X-IRMC-N");
                this.mBuilder.append(VCARD_DATA_SEPARATOR);
                this.mBuilder.append(";");
                this.mBuilder.append(";");
                this.mBuilder.append(";");
                this.mBuilder.append(";");
                this.mBuilder.append(VCARD_END_OF_LINE);
                return;
            }
            return;
        }
        if (!VCardConfig.isVersion40(this.mVCardType)) {
            int i = this.mVCardType;
            if (VCardConfig.isVersion30(i)) {
                String strConstructNameFromElements = VCardUtils.constructNameFromElements(i, asString, asString2, asString3);
                this.mBuilder.append(VCardConstants.PROPERTY_SORT_STRING);
                if (VCardConfig.isVersion30(this.mVCardType) && shouldAppendCharsetParam(strConstructNameFromElements)) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(this.mVCardCharsetParameter);
                }
                this.mBuilder.append(VCARD_DATA_SEPARATOR);
                this.mBuilder.append(escapeCharacters(strConstructNameFromElements));
                this.mBuilder.append(VCARD_END_OF_LINE);
            } else if (this.mIsJapaneseMobilePhone) {
                this.mBuilder.append(VCardConstants.PROPERTY_SOUND);
                this.mBuilder.append(";");
                this.mBuilder.append("X-IRMC-N");
                if (this.mRefrainsQPToNameProperties || (VCardUtils.containsOnlyNonCrLfPrintableAscii(asString) && VCardUtils.containsOnlyNonCrLfPrintableAscii(asString2) && VCardUtils.containsOnlyNonCrLfPrintableAscii(asString3))) {
                    strEscapeCharacters = escapeCharacters(asString);
                    strEscapeCharacters2 = escapeCharacters(asString2);
                    strEscapeCharacters3 = escapeCharacters(asString3);
                } else {
                    strEscapeCharacters = encodeQuotedPrintable(asString);
                    strEscapeCharacters2 = encodeQuotedPrintable(asString2);
                    strEscapeCharacters3 = encodeQuotedPrintable(asString3);
                }
                if (shouldAppendCharsetParam(strEscapeCharacters, strEscapeCharacters2, strEscapeCharacters3)) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(this.mVCardCharsetParameter);
                }
                this.mBuilder.append(VCARD_DATA_SEPARATOR);
                if (TextUtils.isEmpty(strEscapeCharacters)) {
                    z = true;
                } else {
                    this.mBuilder.append(strEscapeCharacters);
                    z = false;
                }
                if (!TextUtils.isEmpty(strEscapeCharacters2)) {
                    if (!z) {
                        this.mBuilder.append(' ');
                    }
                    this.mBuilder.append(strEscapeCharacters2);
                    z = false;
                }
                if (!TextUtils.isEmpty(strEscapeCharacters3)) {
                    if (!z) {
                        this.mBuilder.append(' ');
                    }
                    this.mBuilder.append(strEscapeCharacters3);
                }
                this.mBuilder.append(";");
                this.mBuilder.append(";");
                this.mBuilder.append(";");
                this.mBuilder.append(";");
                this.mBuilder.append(VCARD_END_OF_LINE);
            }
        }
        if (this.mUsesDefactProperty) {
            if (!TextUtils.isEmpty(asString3)) {
                boolean z3 = this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString3);
                String strEncodeQuotedPrintable = z3 ? encodeQuotedPrintable(asString3) : escapeCharacters(asString3);
                this.mBuilder.append(VCardConstants.PROPERTY_X_PHONETIC_FIRST_NAME);
                if (shouldAppendCharsetParam(asString3)) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(this.mVCardCharsetParameter);
                }
                if (z3) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
                }
                this.mBuilder.append(VCARD_DATA_SEPARATOR);
                this.mBuilder.append(strEncodeQuotedPrintable);
                this.mBuilder.append(VCARD_END_OF_LINE);
            }
            if (!TextUtils.isEmpty(asString2)) {
                boolean z4 = this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString2);
                String strEncodeQuotedPrintable2 = z4 ? encodeQuotedPrintable(asString2) : escapeCharacters(asString2);
                this.mBuilder.append(VCardConstants.PROPERTY_X_PHONETIC_MIDDLE_NAME);
                if (shouldAppendCharsetParam(asString2)) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(this.mVCardCharsetParameter);
                }
                if (z4) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
                }
                this.mBuilder.append(VCARD_DATA_SEPARATOR);
                this.mBuilder.append(strEncodeQuotedPrintable2);
                this.mBuilder.append(VCARD_END_OF_LINE);
            }
            if (TextUtils.isEmpty(asString)) {
                return;
            }
            boolean z5 = this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString);
            String strEncodeQuotedPrintable3 = z5 ? encodeQuotedPrintable(asString) : escapeCharacters(asString);
            this.mBuilder.append(VCardConstants.PROPERTY_X_PHONETIC_LAST_NAME);
            if (shouldAppendCharsetParam(asString)) {
                this.mBuilder.append(";");
                this.mBuilder.append(this.mVCardCharsetParameter);
            }
            if (z5) {
                this.mBuilder.append(";");
                this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
            }
            this.mBuilder.append(VCARD_DATA_SEPARATOR);
            this.mBuilder.append(strEncodeQuotedPrintable3);
            this.mBuilder.append(VCARD_END_OF_LINE);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void appendPostalsForDoCoMo(List<ContentValues> list) throws UnsupportedEncodingException {
        ContentValues contentValues;
        Iterator<ContentValues> it = list.iterator();
        ContentValues contentValues2 = null;
        int i = Integer.MAX_VALUE;
        int iIntValue = Integer.MAX_VALUE;
        while (true) {
            if (!it.hasNext()) {
                contentValues = contentValues2;
                break;
            }
            ContentValues next = it.next();
            if (next != null) {
                Integer asInteger = next.getAsInteger("data2");
                Integer num = sPostalTypePriorityMap.get(asInteger);
                int iIntValue2 = num != null ? num.intValue() : Integer.MAX_VALUE;
                if (iIntValue2 < i) {
                    iIntValue = asInteger.intValue();
                    if (iIntValue2 == 0) {
                        contentValues = next;
                        break;
                    } else {
                        contentValues2 = next;
                        i = iIntValue2;
                    }
                } else {
                    continue;
                }
            }
        }
        int i2 = iIntValue;
        if (contentValues == null) {
            Log.w("vCard", "Should not come here. Must have at least one postal data.");
        } else {
            appendPostalLine(i2, contentValues.getAsString("data3"), contentValues, false, true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void appendPostalsForGeneric(List<ContentValues> list) throws UnsupportedEncodingException {
        for (ContentValues contentValues : list) {
            if (contentValues != null) {
                Integer asInteger = contentValues.getAsInteger("data2");
                int iIntValue = asInteger != null ? asInteger.intValue() : 1;
                String asString = contentValues.getAsString("data3");
                Integer asInteger2 = contentValues.getAsInteger("is_primary");
                boolean z = false;
                if (asInteger2 != null && asInteger2.intValue() > 0) {
                    z = true;
                }
                appendPostalLine(iIntValue, asString, contentValues, z, false);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void appendTypeParameter(String str) {
        appendTypeParameter(this.mBuilder, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void appendTypeParameters(List<String> list) {
        boolean z = true;
        for (String str : list) {
            if (VCardConfig.isVersion30(this.mVCardType) || VCardConfig.isVersion40(this.mVCardType)) {
                String stringAsV40ParamValue = VCardConfig.isVersion40(this.mVCardType) ? VCardUtils.toStringAsV40ParamValue(str) : VCardUtils.toStringAsV30ParamValue(str);
                if (!TextUtils.isEmpty(stringAsV40ParamValue)) {
                    if (!z) {
                        this.mBuilder.append(";");
                    }
                    appendTypeParameter(stringAsV40ParamValue);
                    z = false;
                }
            } else if (VCardUtils.isV21Word(str)) {
                if (!z) {
                    this.mBuilder.append(";");
                }
                appendTypeParameter(str);
                z = false;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void appendUncommonPhoneType(StringBuilder sb, Integer num) {
        if (this.mIsDoCoMo) {
            sb.append(VCardConstants.PARAM_TYPE_VOICE);
            return;
        }
        String phoneTypeString = VCardUtils.getPhoneTypeString(num);
        if (phoneTypeString != null) {
            appendTypeParameter(phoneTypeString);
        } else {
            Objects.toString(num);
            Log.e("vCard", "Unknown or unsupported (by vCard) Phone type: ".concat(String.valueOf(num)));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void buildSinglePartNameField(String str, String str2) {
        boolean z = false;
        if (!this.mRefrainsQPToNameProperties && !VCardUtils.containsOnlyNonCrLfPrintableAscii(str2)) {
            z = true;
        }
        String strEncodeQuotedPrintable = z ? encodeQuotedPrintable(str2) : escapeCharacters(str2);
        this.mBuilder.append(str);
        if (shouldAppendCharsetParam(str2)) {
            this.mBuilder.append(";");
            this.mBuilder.append(this.mVCardCharsetParameter);
        }
        if (z) {
            this.mBuilder.append(";");
            this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
        }
        this.mBuilder.append(VCARD_DATA_SEPARATOR);
        this.mBuilder.append(strEncodeQuotedPrintable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean containsNonEmptyName(ContentValues contentValues) {
        return (TextUtils.isEmpty(contentValues.getAsString("data3")) && TextUtils.isEmpty(contentValues.getAsString("data5")) && TextUtils.isEmpty(contentValues.getAsString("data2")) && TextUtils.isEmpty(contentValues.getAsString("data4")) && TextUtils.isEmpty(contentValues.getAsString("data6")) && TextUtils.isEmpty(contentValues.getAsString("data9")) && TextUtils.isEmpty(contentValues.getAsString("data8")) && TextUtils.isEmpty(contentValues.getAsString("data7")) && TextUtils.isEmpty(contentValues.getAsString("data1"))) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private String encodeQuotedPrintable(String str) throws UnsupportedEncodingException {
        byte[] bytes;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            bytes = str.getBytes(this.mCharset);
        } catch (UnsupportedEncodingException unused) {
            Log.e("vCard", "Charset " + this.mCharset + " cannot be used. Try default charset");
            bytes = str.getBytes();
        }
        int i = 0;
        int i2 = 0;
        while (i < bytes.length) {
            sb.append(String.format("=%02X", Byte.valueOf(bytes[i])));
            i++;
            i2 += 3;
            if (i2 >= 67) {
                sb.append("=\r\n");
                i2 = 0;
            }
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String escapeCharacters(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt != '\r') {
                if (cCharAt != ',') {
                    if (cCharAt == '>') {
                        if (this.mIsDoCoMo) {
                            sb.append('\\');
                            sb.append(cCharAt);
                        } else {
                            sb.append(cCharAt);
                        }
                    } else if (cCharAt != '\\') {
                        if (cCharAt == ';') {
                            sb.append("\\;");
                        } else if (cCharAt != '<') {
                            sb.append(cCharAt);
                        }
                    } else if (this.mIsV30OrV40) {
                        sb.append("\\\\");
                    }
                } else if (this.mIsV30OrV40) {
                    sb.append("\\,");
                } else {
                    sb.append(cCharAt);
                }
            } else if (i2 >= length || str.charAt(i) != '\n') {
            }
            i = i2;
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ContentValues getPrimaryContentValueWithStructuredName(List<ContentValues> list) {
        Iterator<ContentValues> it = list.iterator();
        ContentValues contentValues = null;
        ContentValues contentValues2 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ContentValues next = it.next();
            if (next != null) {
                Integer asInteger = next.getAsInteger("is_super_primary");
                if (asInteger != null && asInteger.intValue() > 0) {
                    contentValues = next;
                    break;
                }
                if (contentValues == null) {
                    Integer asInteger2 = next.getAsInteger("is_primary");
                    if (asInteger2 != null && asInteger2.intValue() > 0 && containsNonEmptyName(next)) {
                        contentValues = next;
                    } else if (contentValues2 == null && containsNonEmptyName(next)) {
                        contentValues2 = next;
                    }
                }
            }
        }
        return contentValues == null ? contentValues2 != null ? contentValues2 : new ContentValues() : contentValues;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean shouldAppendCharsetParam(String... strArr) {
        if (!this.mShouldAppendCharsetParam) {
            return false;
        }
        for (String str : strArr) {
            if (!VCardUtils.containsOnlyPrintableAscii(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private List<String> splitPhoneNumbers(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\n') {
                sb.append(cCharAt);
            } else if (sb.length() > 0) {
                arrayList.add(sb.toString());
                sb = new StringBuilder();
            } else {
                cCharAt = '\n';
                sb.append(cCharAt);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private qyc tryConstructPostalStruct(ContentValues contentValues) throws UnsupportedEncodingException {
        String strEscapeCharacters;
        String strEscapeCharacters2;
        String strEscapeCharacters3;
        String strEscapeCharacters4;
        String strEscapeCharacters5;
        String strEscapeCharacters6;
        String asString = contentValues.getAsString("data5");
        String asString2 = contentValues.getAsString("data6");
        String asString3 = contentValues.getAsString("data4");
        String asString4 = contentValues.getAsString("data7");
        String asString5 = contentValues.getAsString("data8");
        String asString6 = contentValues.getAsString("data9");
        String asString7 = contentValues.getAsString("data10");
        String[] strArr = {asString, asString2, asString3, asString4, asString5, asString6, asString7};
        boolean z = false;
        if (VCardUtils.areAllEmpty(strArr)) {
            String asString8 = contentValues.getAsString("data1");
            if (TextUtils.isEmpty(asString8)) {
                return null;
            }
            if (this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString8)) {
                z = true;
            }
            return new qyc(z, !VCardUtils.containsOnlyPrintableAscii(asString8), ";" + (z ? encodeQuotedPrintable(asString8) : escapeCharacters(asString8)) + ";;;;;");
        }
        if (this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(strArr)) {
            z = true;
        }
        boolean z2 = !VCardUtils.containsOnlyPrintableAscii(strArr);
        if (!TextUtils.isEmpty(asString4)) {
            asString2 = TextUtils.isEmpty(asString2) ? asString4 : a.q(asString2, asString4, VCARD_WS);
        } else if (TextUtils.isEmpty(asString2)) {
            asString2 = "";
        }
        if (z) {
            strEscapeCharacters = encodeQuotedPrintable(asString);
            strEscapeCharacters2 = encodeQuotedPrintable(asString3);
            strEscapeCharacters3 = encodeQuotedPrintable(asString2);
            strEscapeCharacters4 = encodeQuotedPrintable(asString5);
            strEscapeCharacters5 = encodeQuotedPrintable(asString6);
            strEscapeCharacters6 = encodeQuotedPrintable(asString7);
        } else {
            strEscapeCharacters = escapeCharacters(asString);
            strEscapeCharacters2 = escapeCharacters(asString3);
            strEscapeCharacters3 = escapeCharacters(asString2);
            strEscapeCharacters4 = escapeCharacters(asString5);
            strEscapeCharacters5 = escapeCharacters(asString6);
            strEscapeCharacters6 = escapeCharacters(asString7);
        }
        return new qyc(z, z2, strEscapeCharacters + ";;" + strEscapeCharacters2 + ";" + strEscapeCharacters3 + ";" + strEscapeCharacters4 + ";" + strEscapeCharacters5 + ";" + strEscapeCharacters6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void appendAndroidSpecificProperty(String str, ContentValues contentValues) {
        if (sAllowedAndroidPropertySet.contains(str)) {
            ArrayList arrayList = new ArrayList();
            for (int i = 1; i <= 15; i++) {
                String asString = contentValues.getAsString(a.g(i, GroupManagementRequest.DATA_TAG));
                if (asString == null) {
                    asString = "";
                }
                arrayList.add(asString);
            }
            boolean z = this.mShouldAppendCharsetParam && !VCardUtils.containsOnlyNonCrLfPrintableAscii(arrayList);
            boolean z2 = this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(arrayList);
            this.mBuilder.append(VCardConstants.PROPERTY_X_ANDROID_CUSTOM);
            if (z) {
                this.mBuilder.append(";");
                this.mBuilder.append(this.mVCardCharsetParameter);
            }
            if (z2) {
                this.mBuilder.append(";");
                this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
            }
            this.mBuilder.append(VCARD_DATA_SEPARATOR);
            this.mBuilder.append(str);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = (String) arrayList.get(i2);
                String strEncodeQuotedPrintable = z2 ? encodeQuotedPrintable(str2) : escapeCharacters(str2);
                this.mBuilder.append(";");
                this.mBuilder.append(strEncodeQuotedPrintable);
            }
            this.mBuilder.append(VCARD_END_OF_LINE);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void appendEmailLine(int i, String str, String str2, boolean z) throws UnsupportedEncodingException {
        String strConcat = VCardConstants.PARAM_TYPE_CELL;
        if (i != 0) {
            if (i == 1) {
                strConcat = VCardConstants.PARAM_TYPE_HOME;
            } else if (i == 2) {
                strConcat = VCardConstants.PARAM_TYPE_WORK;
            } else if (i == 3) {
                strConcat = null;
            } else if (i != 4) {
                Log.e("vCard", a.g(i, "Unknown Email type: "));
                strConcat = null;
            }
        } else if (!VCardUtils.isMobilePhoneLabel(str)) {
            if (!TextUtils.isEmpty(str) && VCardUtils.containsOnlyAlphaDigitHyphen(str)) {
                strConcat = "X-".concat(String.valueOf(str));
            }
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add("PREF");
        }
        if (!TextUtils.isEmpty(strConcat)) {
            arrayList.add(strConcat);
        }
        appendLineWithCharsetAndQPDetection(VCardConstants.PROPERTY_EMAIL, arrayList, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public VCardBuilder appendEmails(List<ContentValues> list) throws UnsupportedEncodingException {
        if (list != null) {
            HashSet hashSet = new HashSet();
            boolean z = false;
            for (ContentValues contentValues : list) {
                String asString = contentValues.getAsString("data1");
                if (asString != null) {
                    asString = asString.trim();
                }
                if (!TextUtils.isEmpty(asString)) {
                    Integer asInteger = contentValues.getAsInteger("data2");
                    int iIntValue = asInteger != null ? asInteger.intValue() : 3;
                    String asString2 = contentValues.getAsString("data3");
                    Integer asInteger2 = contentValues.getAsInteger("is_primary");
                    boolean z2 = asInteger2 != null && asInteger2.intValue() > 0;
                    if (hashSet.add(asString)) {
                        appendEmailLine(iIntValue, asString2, asString, z2);
                    }
                    z = true;
                }
            }
            if (!z) {
                if (this.mIsDoCoMo) {
                    appendEmailLine(1, "", "", false);
                }
            }
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardBuilder appendEvents(List<ContentValues> list) throws UnsupportedEncodingException {
        if (list != null) {
            Iterator<ContentValues> it = list.iterator();
            String str = null;
            String str2 = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ContentValues next = it.next();
                if (next != null) {
                    Integer asInteger = next.getAsInteger("data2");
                    if (asInteger != null && asInteger.intValue() == 3) {
                        String asString = next.getAsString("data1");
                        if (asString != null) {
                            Integer asInteger2 = next.getAsInteger("is_super_primary");
                            if (asInteger2 != null && asInteger2.intValue() > 0) {
                                str = asString;
                                break;
                            }
                            Integer asInteger3 = next.getAsInteger("is_primary");
                            if (asInteger3 != null && asInteger3.intValue() > 0) {
                                str = asString;
                            } else if (str2 == null) {
                                str2 = asString;
                            }
                        } else {
                            continue;
                        }
                    } else if (this.mUsesAndroidProperty) {
                        appendAndroidSpecificProperty("vnd.android.cursor.item/contact_event", next);
                    }
                }
            }
            if (str != null) {
                appendLineWithCharsetAndQPDetection(VCardConstants.PROPERTY_BDAY, str.trim());
                return this;
            }
            if (str2 != null) {
                appendLineWithCharsetAndQPDetection(VCardConstants.PROPERTY_BDAY, str2.trim());
            }
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardBuilder appendIms(List<ContentValues> list) throws UnsupportedEncodingException {
        String propertyNameForIm;
        if (list != null) {
            for (ContentValues contentValues : list) {
                Integer asInteger = contentValues.getAsInteger("data5");
                if (asInteger != null && (propertyNameForIm = VCardUtils.getPropertyNameForIm(asInteger.intValue())) != null) {
                    String asString = contentValues.getAsString("data1");
                    if (asString != null) {
                        asString = asString.trim();
                    }
                    if (!TextUtils.isEmpty(asString)) {
                        Integer asInteger2 = contentValues.getAsInteger("data2");
                        String strConcat = null;
                        if (asInteger2 != null) {
                            int iIntValue = asInteger2.intValue();
                            if (iIntValue == 0) {
                                String asString2 = contentValues.getAsString("data3");
                                if (asString2 != null) {
                                    strConcat = "X-".concat(asString2);
                                }
                            } else if (iIntValue == 1) {
                                strConcat = VCardConstants.PARAM_TYPE_HOME;
                            } else if (iIntValue == 2) {
                                strConcat = VCardConstants.PARAM_TYPE_WORK;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        if (!TextUtils.isEmpty(strConcat)) {
                            arrayList.add(strConcat);
                        }
                        Integer asInteger3 = contentValues.getAsInteger("is_primary");
                        if (asInteger3 != null && asInteger3.intValue() > 0) {
                            arrayList.add("PREF");
                        }
                        appendLineWithCharsetAndQPDetection(propertyNameForIm, arrayList, asString);
                    }
                }
            }
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void appendLine(String str, String str2) throws UnsupportedEncodingException {
        appendLine(str, str2, false, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void appendLineWithCharsetAndQPDetection(String str, String str2) throws UnsupportedEncodingException {
        appendLineWithCharsetAndQPDetection(str, (List<String>) null, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardBuilder appendNameProperties(List<ContentValues> list) throws UnsupportedEncodingException {
        String strEscapeCharacters;
        String strEscapeCharacters2;
        String strEscapeCharacters3;
        String strEscapeCharacters4;
        String strEscapeCharacters5;
        boolean z;
        if (VCardConfig.isVersion40(this.mVCardType)) {
            appendNamePropertiesV40(list);
            return this;
        }
        if (list == null || list.isEmpty()) {
            if (VCardConfig.isVersion30(this.mVCardType)) {
                appendLine(VCardConstants.PROPERTY_N, "");
                appendLine(VCardConstants.PROPERTY_FN, "");
                return this;
            }
            if (this.mIsDoCoMo) {
                appendLine(VCardConstants.PROPERTY_N, "");
            }
            return this;
        }
        ContentValues primaryContentValueWithStructuredName = getPrimaryContentValueWithStructuredName(list);
        String asString = primaryContentValueWithStructuredName.getAsString("data3");
        String asString2 = primaryContentValueWithStructuredName.getAsString("data5");
        String asString3 = primaryContentValueWithStructuredName.getAsString("data2");
        String asString4 = primaryContentValueWithStructuredName.getAsString("data4");
        String asString5 = primaryContentValueWithStructuredName.getAsString("data6");
        String asString6 = primaryContentValueWithStructuredName.getAsString("data1");
        if (!TextUtils.isEmpty(asString) || !TextUtils.isEmpty(asString3)) {
            boolean zShouldAppendCharsetParam = shouldAppendCharsetParam(asString, asString3, asString2, asString4, asString5);
            boolean z2 = (this.mRefrainsQPToNameProperties || (VCardUtils.containsOnlyNonCrLfPrintableAscii(asString) && VCardUtils.containsOnlyNonCrLfPrintableAscii(asString3) && VCardUtils.containsOnlyNonCrLfPrintableAscii(asString2) && VCardUtils.containsOnlyNonCrLfPrintableAscii(asString4) && VCardUtils.containsOnlyNonCrLfPrintableAscii(asString5))) ? false : true;
            if (TextUtils.isEmpty(asString6)) {
                asString6 = VCardUtils.constructNameFromElements(VCardConfig.getNameOrderType(this.mVCardType), asString, asString2, asString3, asString4, asString5);
            }
            boolean zShouldAppendCharsetParam2 = shouldAppendCharsetParam(asString6);
            boolean z3 = (this.mRefrainsQPToNameProperties || VCardUtils.containsOnlyNonCrLfPrintableAscii(asString6)) ? false : true;
            if (z2) {
                strEscapeCharacters = encodeQuotedPrintable(asString);
                strEscapeCharacters2 = encodeQuotedPrintable(asString3);
                strEscapeCharacters3 = encodeQuotedPrintable(asString2);
                strEscapeCharacters4 = encodeQuotedPrintable(asString4);
                strEscapeCharacters5 = encodeQuotedPrintable(asString5);
            } else {
                strEscapeCharacters = escapeCharacters(asString);
                strEscapeCharacters2 = escapeCharacters(asString3);
                strEscapeCharacters3 = escapeCharacters(asString2);
                strEscapeCharacters4 = escapeCharacters(asString4);
                strEscapeCharacters5 = escapeCharacters(asString5);
            }
            String strEncodeQuotedPrintable = z3 ? encodeQuotedPrintable(asString6) : escapeCharacters(asString6);
            this.mBuilder.append(VCardConstants.PROPERTY_N);
            if (this.mIsDoCoMo) {
                if (zShouldAppendCharsetParam) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(this.mVCardCharsetParameter);
                }
                if (z2) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
                }
                this.mBuilder.append(VCARD_DATA_SEPARATOR);
                this.mBuilder.append(asString6);
                this.mBuilder.append(";");
                this.mBuilder.append(";");
                this.mBuilder.append(";");
                this.mBuilder.append(";");
                z = zShouldAppendCharsetParam2;
            } else {
                if (zShouldAppendCharsetParam) {
                    this.mBuilder.append(";");
                    z = zShouldAppendCharsetParam2;
                    this.mBuilder.append(this.mVCardCharsetParameter);
                } else {
                    z = zShouldAppendCharsetParam2;
                }
                if (z2) {
                    this.mBuilder.append(";");
                    this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
                }
                this.mBuilder.append(VCARD_DATA_SEPARATOR);
                this.mBuilder.append(strEscapeCharacters);
                this.mBuilder.append(";");
                this.mBuilder.append(strEscapeCharacters2);
                this.mBuilder.append(";");
                this.mBuilder.append(strEscapeCharacters3);
                this.mBuilder.append(";");
                this.mBuilder.append(strEscapeCharacters4);
                this.mBuilder.append(";");
                this.mBuilder.append(strEscapeCharacters5);
            }
            this.mBuilder.append(VCARD_END_OF_LINE);
            this.mBuilder.append(VCardConstants.PROPERTY_FN);
            if (z) {
                this.mBuilder.append(";");
                this.mBuilder.append(this.mVCardCharsetParameter);
            }
            if (z3) {
                this.mBuilder.append(";");
                this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
            }
            this.mBuilder.append(VCARD_DATA_SEPARATOR);
            this.mBuilder.append(strEncodeQuotedPrintable);
            this.mBuilder.append(VCARD_END_OF_LINE);
        } else if (!TextUtils.isEmpty(asString6)) {
            buildSinglePartNameField(VCardConstants.PROPERTY_N, asString6);
            this.mBuilder.append(";");
            this.mBuilder.append(";");
            this.mBuilder.append(";");
            this.mBuilder.append(";");
            this.mBuilder.append(VCARD_END_OF_LINE);
            buildSinglePartNameField(VCardConstants.PROPERTY_FN, asString6);
            this.mBuilder.append(VCARD_END_OF_LINE);
        } else if (VCardConfig.isVersion30(this.mVCardType)) {
            appendLine(VCardConstants.PROPERTY_N, "");
            appendLine(VCardConstants.PROPERTY_FN, "");
        } else if (this.mIsDoCoMo) {
            appendLine(VCardConstants.PROPERTY_N, "");
        }
        appendPhoneticNameFields(primaryContentValueWithStructuredName);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardBuilder appendNickNames(List<ContentValues> list) throws UnsupportedEncodingException {
        boolean z;
        if (!this.mIsV30OrV40) {
            z = this.mUsesAndroidProperty;
            return this;
        }
        if (list != null) {
            for (ContentValues contentValues : list) {
                String asString = contentValues.getAsString("data1");
                if (!TextUtils.isEmpty(asString)) {
                    if (z) {
                        appendAndroidSpecificProperty("vnd.android.cursor.item/nickname", contentValues);
                    } else {
                        appendLineWithCharsetAndQPDetection(VCardConstants.PROPERTY_NICKNAME, asString);
                    }
                }
            }
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardBuilder appendNotes(List<ContentValues> list) throws UnsupportedEncodingException {
        if (list != null) {
            boolean z = false;
            if (this.mOnlyOneNoteFieldIsAvailable) {
                StringBuilder sb = new StringBuilder();
                Iterator<ContentValues> it = list.iterator();
                boolean z2 = true;
                while (it.hasNext()) {
                    String asString = it.next().getAsString("data1");
                    if (asString == null) {
                        asString = "";
                    }
                    if (asString.length() > 0) {
                        if (!z2) {
                            sb.append('\n');
                        }
                        sb.append(asString);
                        z2 = false;
                    }
                }
                String string = sb.toString();
                boolean z3 = !VCardUtils.containsOnlyPrintableAscii(string);
                if (this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(string)) {
                    z = true;
                }
                appendLine(VCardConstants.PROPERTY_NOTE, string, z3, z);
                return this;
            }
            Iterator<ContentValues> it2 = list.iterator();
            while (it2.hasNext()) {
                String asString2 = it2.next().getAsString("data1");
                if (!TextUtils.isEmpty(asString2)) {
                    appendLine(VCardConstants.PROPERTY_NOTE, asString2, !VCardUtils.containsOnlyPrintableAscii(asString2), this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString2));
                }
            }
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardBuilder appendOrganizations(List<ContentValues> list) throws UnsupportedEncodingException {
        if (list != null) {
            for (ContentValues contentValues : list) {
                String asString = contentValues.getAsString("data1");
                if (asString != null) {
                    asString = asString.trim();
                }
                String asString2 = contentValues.getAsString("data5");
                if (asString2 != null) {
                    asString2 = asString2.trim();
                }
                String asString3 = contentValues.getAsString("data4");
                if (asString3 != null) {
                    asString3 = asString3.trim();
                }
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(asString)) {
                    arrayList.add(asString);
                }
                if (!TextUtils.isEmpty(asString2)) {
                    if (arrayList.isEmpty()) {
                        arrayList.add("");
                    }
                    arrayList.add(asString2);
                }
                appendLine(VCardConstants.PROPERTY_ORG, arrayList, !VCardUtils.containsOnlyPrintableAscii(arrayList), this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(arrayList));
                if (!TextUtils.isEmpty(asString3)) {
                    appendLine(VCardConstants.PROPERTY_TITLE, asString3, !VCardUtils.containsOnlyPrintableAscii(asString3), this.mShouldUseQuotedPrintable && !VCardUtils.containsOnlyNonCrLfPrintableAscii(asString3));
                }
            }
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public VCardBuilder appendPhones(List<ContentValues> list, VCardPhoneNumberTranslationCallback vCardPhoneNumberTranslationCallback) {
        if (list != null) {
            HashSet hashSet = new HashSet();
            boolean z = false;
            for (ContentValues contentValues : list) {
                Integer asInteger = contentValues.getAsInteger("data2");
                String asString = contentValues.getAsString("data3");
                Integer asInteger2 = contentValues.getAsInteger("is_primary");
                boolean z2 = asInteger2 != null && asInteger2.intValue() > 0;
                String asString2 = contentValues.getAsString("data1");
                if (asString2 != null) {
                    asString2 = asString2.trim();
                }
                if (!TextUtils.isEmpty(asString2)) {
                    int iIntValue = asInteger != null ? asInteger.intValue() : 1;
                    if (vCardPhoneNumberTranslationCallback != null) {
                        String strOnValueReceived = vCardPhoneNumberTranslationCallback.onValueReceived(asString2, iIntValue, asString, z2);
                        if (hashSet.add(strOnValueReceived)) {
                            appendTelLine(Integer.valueOf(iIntValue), asString, strOnValueReceived, z2);
                        }
                    } else if (iIntValue == 6 || VCardConfig.refrainPhoneNumberFormatting(this.mVCardType)) {
                        if (hashSet.add(asString2)) {
                            appendTelLine(Integer.valueOf(iIntValue), asString, asString2, z2);
                        }
                        z = true;
                    } else {
                        List<String> listSplitPhoneNumbers = splitPhoneNumbers(asString2);
                        if (!listSplitPhoneNumbers.isEmpty()) {
                            for (String str : listSplitPhoneNumbers) {
                                if (!hashSet.contains(str)) {
                                    String strReplace = str.replace(',', 'p').replace(';', 'w');
                                    if (TextUtils.equals(strReplace, str)) {
                                        StringBuilder sb = new StringBuilder();
                                        int length = str.length();
                                        for (int i = 0; i < length; i++) {
                                            char cCharAt = str.charAt(i);
                                            if (Character.isDigit(cCharAt)) {
                                                sb.append(cCharAt);
                                            } else if (cCharAt == '+') {
                                                cCharAt = '+';
                                                sb.append(cCharAt);
                                            }
                                        }
                                        strReplace = VCardUtils.PhoneNumberUtilsPort.formatNumber(sb.toString(), VCardUtils.getPhoneNumberFormat(this.mVCardType));
                                    }
                                    if (VCardConfig.isVersion40(this.mVCardType) && !TextUtils.isEmpty(strReplace) && !strReplace.startsWith("tel:")) {
                                        strReplace = "tel:".concat(String.valueOf(strReplace));
                                    }
                                    hashSet.add(str);
                                    appendTelLine(Integer.valueOf(iIntValue), asString, strReplace, z2);
                                }
                            }
                            z = true;
                        }
                    }
                }
            }
            if (!z) {
                if (this.mIsDoCoMo) {
                    appendTelLine(1, "", "", false);
                }
            }
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void appendPhotoLine(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("PHOTO;");
        if (this.mIsV30OrV40) {
            sb.append(VCARD_PARAM_ENCODING_BASE64_AS_B);
        } else {
            sb.append(VCARD_PARAM_ENCODING_BASE64_V21);
        }
        sb.append(";");
        appendTypeParameter(sb, str2);
        sb.append(VCARD_DATA_SEPARATOR);
        sb.append(str);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        int length = string.length();
        int i = 73;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            sb2.append(string.charAt(i3));
            i2++;
            if (i2 > i) {
                sb2.append("\r\n ");
                i = 72;
                i2 = 0;
            }
        }
        this.mBuilder.append((CharSequence) sb2);
        this.mBuilder.append(VCARD_END_OF_LINE);
        this.mBuilder.append(VCARD_END_OF_LINE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardBuilder appendPhotos(List<ContentValues> list) {
        byte[] asByteArray;
        if (list != null) {
            for (ContentValues contentValues : list) {
                if (contentValues != null && (asByteArray = contentValues.getAsByteArray("data15")) != null) {
                    String strGuessImageType = VCardUtils.guessImageType(asByteArray);
                    if (strGuessImageType == null) {
                        Log.d("vCard", "Unknown photo type. Ignored.");
                    } else {
                        String str = new String(Base64.encode(asByteArray, 2));
                        if (!TextUtils.isEmpty(str)) {
                            appendPhotoLine(str, strGuessImageType);
                        }
                    }
                }
            }
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void appendPostalLine(int i, String str, ContentValues contentValues, boolean z, boolean z2) throws UnsupportedEncodingException {
        boolean z3;
        String str2;
        boolean z4;
        qyc qycVarTryConstructPostalStruct = tryConstructPostalStruct(contentValues);
        if (qycVarTryConstructPostalStruct != null) {
            boolean z5 = qycVarTryConstructPostalStruct.a;
            z3 = qycVarTryConstructPostalStruct.b;
            str2 = qycVarTryConstructPostalStruct.c;
            z4 = z5;
        } else {
            if (!z2) {
                return;
            }
            z4 = false;
            str2 = "";
            z3 = false;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add("PREF");
        }
        if (i != 0) {
            if (i == 1) {
                arrayList.add(VCardConstants.PARAM_TYPE_HOME);
            } else if (i == 2) {
                arrayList.add(VCardConstants.PARAM_TYPE_WORK);
            } else if (i != 3) {
                Log.e("vCard", a.g(i, "Unknown StructuredPostal type: "));
            }
        } else if (!TextUtils.isEmpty(str) && VCardUtils.containsOnlyAlphaDigitHyphen(str)) {
            arrayList.add("X-".concat(String.valueOf(str)));
        }
        this.mBuilder.append(VCardConstants.PROPERTY_ADR);
        if (!arrayList.isEmpty()) {
            this.mBuilder.append(";");
            appendTypeParameters(arrayList);
        }
        if (z3) {
            this.mBuilder.append(";");
            this.mBuilder.append(this.mVCardCharsetParameter);
        }
        if (z4) {
            this.mBuilder.append(";");
            this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
        }
        this.mBuilder.append(VCARD_DATA_SEPARATOR);
        this.mBuilder.append(str2);
        this.mBuilder.append(VCARD_END_OF_LINE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardBuilder appendPostals(List<ContentValues> list) throws UnsupportedEncodingException {
        if (list != null && !list.isEmpty()) {
            if (this.mIsDoCoMo) {
                appendPostalsForDoCoMo(list);
                return this;
            }
            appendPostalsForGeneric(list);
            return this;
        }
        if (this.mIsDoCoMo) {
            this.mBuilder.append(VCardConstants.PROPERTY_ADR);
            this.mBuilder.append(";");
            this.mBuilder.append(VCardConstants.PARAM_TYPE_HOME);
            this.mBuilder.append(VCARD_DATA_SEPARATOR);
            this.mBuilder.append(VCARD_END_OF_LINE);
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardBuilder appendRelation(List<ContentValues> list) {
        if (this.mUsesAndroidProperty && list != null) {
            for (ContentValues contentValues : list) {
                if (contentValues != null) {
                    appendAndroidSpecificProperty("vnd.android.cursor.item/relation", contentValues);
                }
            }
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardBuilder appendSipAddresses(List<ContentValues> list) throws UnsupportedEncodingException {
        boolean z;
        if (!this.mIsV30OrV40) {
            z = this.mUsesDefactProperty;
            return this;
        }
        if (list != null) {
            Iterator<ContentValues> it = list.iterator();
            while (it.hasNext()) {
                String asString = it.next().getAsString("data1");
                if (!TextUtils.isEmpty(asString)) {
                    if (z) {
                        if (asString.startsWith("sip:")) {
                            if (asString.length() != 4) {
                                asString = asString.substring(4);
                            }
                        }
                        appendLineWithCharsetAndQPDetection(VCardConstants.PROPERTY_X_SIP, asString);
                    } else {
                        if (!asString.startsWith("sip:")) {
                            asString = "sip:".concat(String.valueOf(asString));
                        }
                        appendLineWithCharsetAndQPDetection(true != VCardConfig.isVersion40(this.mVCardType) ? VCardConstants.PROPERTY_IMPP : VCardConstants.PROPERTY_TEL, asString);
                    }
                }
            }
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void appendTelLine(Integer num, String str, String str2, boolean z) {
        this.mBuilder.append(VCardConstants.PROPERTY_TEL);
        this.mBuilder.append(";");
        int iIntValue = num == null ? 7 : num.intValue();
        ArrayList arrayList = new ArrayList();
        switch (iIntValue) {
            case 0:
                if (TextUtils.isEmpty(str)) {
                    arrayList.add(VCardConstants.PARAM_TYPE_VOICE);
                } else if (VCardUtils.isMobilePhoneLabel(str)) {
                    arrayList.add(VCardConstants.PARAM_TYPE_CELL);
                } else if (this.mIsV30OrV40) {
                    arrayList.add(str);
                } else {
                    String strD = ejuf.d(str);
                    if (VCardUtils.isValidInV21ButUnknownToContactsPhoteType(strD)) {
                        arrayList.add(strD);
                    } else if (VCardUtils.containsOnlyAlphaDigitHyphen(str)) {
                        arrayList.add("X-".concat(String.valueOf(str)));
                    }
                }
                if (z) {
                    arrayList.add("PREF");
                    break;
                }
                break;
            case 1:
                arrayList.addAll(Arrays.asList(VCardConstants.PARAM_TYPE_HOME));
                if (z) {
                }
                break;
            case 2:
                arrayList.add(VCardConstants.PARAM_TYPE_CELL);
                if (z) {
                }
                break;
            case 3:
                arrayList.addAll(Arrays.asList(VCardConstants.PARAM_TYPE_WORK));
                if (z) {
                }
                break;
            case 4:
                arrayList.addAll(Arrays.asList(VCardConstants.PARAM_TYPE_WORK, VCardConstants.PARAM_TYPE_FAX));
                if (z) {
                }
                break;
            case 5:
                arrayList.addAll(Arrays.asList(VCardConstants.PARAM_TYPE_HOME, VCardConstants.PARAM_TYPE_FAX));
                if (z) {
                }
                break;
            case 6:
                if (this.mIsDoCoMo) {
                    arrayList.add(VCardConstants.PARAM_TYPE_VOICE);
                } else {
                    arrayList.add(VCardConstants.PARAM_TYPE_PAGER);
                }
                if (z) {
                }
                break;
            case 7:
                arrayList.add(VCardConstants.PARAM_TYPE_VOICE);
                if (z) {
                }
                break;
            case 8:
            case 14:
            case 16:
            case 19:
            default:
                if (z) {
                }
                break;
            case 9:
                arrayList.add(VCardConstants.PARAM_TYPE_CAR);
                if (z) {
                }
                break;
            case 10:
                arrayList.add(VCardConstants.PARAM_TYPE_WORK);
                arrayList.add("PREF");
                break;
            case 11:
                arrayList.add(VCardConstants.PARAM_TYPE_ISDN);
                if (z) {
                }
                break;
            case 12:
                break;
            case 13:
                arrayList.add(VCardConstants.PARAM_TYPE_FAX);
                if (z) {
                }
                break;
            case 15:
                arrayList.add(VCardConstants.PARAM_TYPE_TLX);
                if (z) {
                }
                break;
            case 17:
                arrayList.addAll(Arrays.asList(VCardConstants.PARAM_TYPE_WORK, VCardConstants.PARAM_TYPE_CELL));
                if (z) {
                }
                break;
            case 18:
                arrayList.add(VCardConstants.PARAM_TYPE_WORK);
                if (this.mIsDoCoMo) {
                    arrayList.add(VCardConstants.PARAM_TYPE_VOICE);
                } else {
                    arrayList.add(VCardConstants.PARAM_TYPE_PAGER);
                }
                if (z) {
                }
                break;
            case 20:
                arrayList.add(VCardConstants.PARAM_TYPE_MSG);
                if (z) {
                }
                break;
        }
        if (arrayList.isEmpty()) {
            appendUncommonPhoneType(this.mBuilder, Integer.valueOf(iIntValue));
        } else {
            appendTypeParameters(arrayList);
        }
        this.mBuilder.append(VCARD_DATA_SEPARATOR);
        this.mBuilder.append(str2);
        this.mBuilder.append(VCARD_END_OF_LINE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardBuilder appendWebsites(List<ContentValues> list) throws UnsupportedEncodingException {
        if (list != null) {
            Iterator<ContentValues> it = list.iterator();
            while (it.hasNext()) {
                String asString = it.next().getAsString("data1");
                if (asString != null) {
                    asString = asString.trim();
                }
                if (!TextUtils.isEmpty(asString)) {
                    appendLineWithCharsetAndQPDetection(VCardConstants.PROPERTY_URL, asString);
                }
            }
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void clear() throws UnsupportedEncodingException {
        this.mBuilder = new StringBuilder();
        this.mEndAppended = false;
        appendLine(VCardConstants.PROPERTY_BEGIN, VCARD_DATA_VCARD);
        if (VCardConfig.isVersion40(this.mVCardType)) {
            appendLine(VCardConstants.PROPERTY_VERSION, VCardConstants.VERSION_V40);
            return;
        }
        int i = this.mVCardType;
        if (VCardConfig.isVersion30(i)) {
            appendLine(VCardConstants.PROPERTY_VERSION, VCardConstants.VERSION_V30);
            return;
        }
        if (!VCardConfig.isVersion21(i)) {
            Log.w("vCard", "Unknown vCard version detected.");
        }
        appendLine(VCardConstants.PROPERTY_VERSION, VCardConstants.VERSION_V21);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() throws UnsupportedEncodingException {
        if (!this.mEndAppended) {
            if (this.mIsDoCoMo) {
                appendLine(VCardConstants.PROPERTY_X_CLASS, VCARD_DATA_PUBLIC);
                appendLine(VCardConstants.PROPERTY_X_REDUCTION, "");
                appendLine(VCardConstants.PROPERTY_X_NO, "");
                appendLine(VCardConstants.PROPERTY_X_DCM_HMN_MODE, "");
            }
            appendLine(VCardConstants.PROPERTY_END, VCARD_DATA_VCARD);
            this.mEndAppended = true;
        }
        return this.mBuilder.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public VCardBuilder(int i, String str) throws UnsupportedEncodingException {
        String strConcat;
        this.mVCardType = i;
        if (VCardConfig.isVersion40(i)) {
            Log.w("vCard", "Should not use vCard 4.0 when building vCard. It is not officially published yet.");
        }
        this.mIsV30OrV40 = VCardConfig.isVersion30(i) || VCardConfig.isVersion40(i);
        this.mShouldUseQuotedPrintable = VCardConfig.shouldUseQuotedPrintable(i);
        this.mIsDoCoMo = VCardConfig.isDoCoMo(i);
        this.mIsJapaneseMobilePhone = VCardConfig.needsToConvertPhoneticString(i);
        this.mOnlyOneNoteFieldIsAvailable = VCardConfig.onlyOneNoteFieldIsAvailable(i);
        this.mUsesAndroidProperty = VCardConfig.usesAndroidSpecificProperty(i);
        this.mUsesDefactProperty = VCardConfig.usesDefactProperty(i);
        this.mRefrainsQPToNameProperties = VCardConfig.shouldRefrainQPToNameProperties(i);
        this.mAppendTypeParamName = VCardConfig.appendTypeParamName(i);
        this.mNeedsToConvertPhoneticString = VCardConfig.needsToConvertPhoneticString(i);
        this.mShouldAppendCharsetParam = (VCardConfig.isVersion30(i) && ejuf.e("UTF-8", str)) ? false : true;
        if (VCardConfig.isDoCoMo(i)) {
            if (ejuf.e(SHIFT_JIS, str) || !TextUtils.isEmpty(str)) {
                this.mCharset = str;
            } else {
                this.mCharset = SHIFT_JIS;
            }
            this.mVCardCharsetParameter = "CHARSET=SHIFT_JIS";
        } else {
            if (TextUtils.isEmpty(str)) {
                Log.i("vCard", "Use the charset \"UTF-8\" for export.");
                this.mCharset = "UTF-8";
                strConcat = "CHARSET=UTF-8";
            } else {
                this.mCharset = str;
                strConcat = "CHARSET=".concat(String.valueOf(str));
            }
            this.mVCardCharsetParameter = strConcat;
        }
        clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private void appendTypeParameter(StringBuilder sb, String str) {
        if (VCardConfig.isVersion40(this.mVCardType) || ((VCardConfig.isVersion30(this.mVCardType) || this.mAppendTypeParamName) && !this.mIsDoCoMo)) {
            sb.append("TYPE=");
        }
        sb.append(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void appendLine(String str, String str2, boolean z, boolean z2) throws UnsupportedEncodingException {
        appendLine(str, (List<String>) null, str2, z, z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void appendLineWithCharsetAndQPDetection(String str, List<String> list) throws UnsupportedEncodingException {
        appendLineWithCharsetAndQPDetection(str, (List<String>) null, list);
    }

    public void appendLine(String str, List<String> list) throws UnsupportedEncodingException {
        appendLine(str, list, false, false);
    }

    public void appendLineWithCharsetAndQPDetection(String str, List<String> list, String str2) throws UnsupportedEncodingException {
        String str3;
        List<String> list2;
        String str4;
        boolean z;
        VCardBuilder vCardBuilder;
        boolean z2 = !VCardUtils.containsOnlyPrintableAscii(str2);
        if (!this.mShouldUseQuotedPrintable || VCardUtils.containsOnlyNonCrLfPrintableAscii(str2)) {
            str3 = str;
            list2 = list;
            str4 = str2;
            z = false;
            vCardBuilder = this;
        } else {
            vCardBuilder = this;
            str3 = str;
            list2 = list;
            str4 = str2;
            z = true;
        }
        vCardBuilder.appendLine(str3, list2, str4, z2, z);
    }

    public void appendLine(String str, List<String> list, String str2) throws UnsupportedEncodingException {
        appendLine(str, list, str2, false, false);
    }

    public void appendLine(String str, List<String> list, String str2, boolean z, boolean z2) throws UnsupportedEncodingException {
        String strEscapeCharacters;
        this.mBuilder.append(str);
        if (list != null && !list.isEmpty()) {
            this.mBuilder.append(";");
            appendTypeParameters(list);
        }
        if (z) {
            this.mBuilder.append(";");
            this.mBuilder.append(this.mVCardCharsetParameter);
        }
        if (z2) {
            this.mBuilder.append(";");
            this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
            strEscapeCharacters = encodeQuotedPrintable(str2);
        } else {
            strEscapeCharacters = escapeCharacters(str2);
        }
        this.mBuilder.append(VCARD_DATA_SEPARATOR);
        this.mBuilder.append(strEscapeCharacters);
        this.mBuilder.append(VCARD_END_OF_LINE);
    }

    public void appendLineWithCharsetAndQPDetection(String str, List<String> list, List<String> list2) throws UnsupportedEncodingException {
        VCardBuilder vCardBuilder;
        String str2;
        List<String> list3;
        List<String> list4;
        boolean z;
        boolean z2 = this.mShouldAppendCharsetParam && !VCardUtils.containsOnlyNonCrLfPrintableAscii(list2);
        if (!this.mShouldUseQuotedPrintable || VCardUtils.containsOnlyNonCrLfPrintableAscii(list2)) {
            vCardBuilder = this;
            str2 = str;
            list3 = list;
            list4 = list2;
            z = false;
        } else {
            vCardBuilder = this;
            str2 = str;
            list3 = list;
            list4 = list2;
            z = true;
        }
        vCardBuilder.appendLine(str2, list3, list4, z2, z);
    }

    public void appendLine(String str, List<String> list, List<String> list2, boolean z, boolean z2) throws UnsupportedEncodingException {
        String strEscapeCharacters;
        this.mBuilder.append(str);
        if (list != null && !list.isEmpty()) {
            this.mBuilder.append(";");
            appendTypeParameters(list);
        }
        if (z) {
            this.mBuilder.append(";");
            this.mBuilder.append(this.mVCardCharsetParameter);
        }
        if (z2) {
            this.mBuilder.append(";");
            this.mBuilder.append(VCARD_PARAM_ENCODING_QP);
        }
        this.mBuilder.append(VCARD_DATA_SEPARATOR);
        boolean z3 = true;
        for (String str2 : list2) {
            if (z2) {
                strEscapeCharacters = encodeQuotedPrintable(str2);
            } else {
                strEscapeCharacters = escapeCharacters(str2);
            }
            if (!z3) {
                this.mBuilder.append(";");
            }
            this.mBuilder.append(strEscapeCharacters);
            z3 = false;
        }
        this.mBuilder.append(VCARD_END_OF_LINE);
    }

    public void appendLine(String str, List<String> list, boolean z, boolean z2) throws UnsupportedEncodingException {
        appendLine(str, (List<String>) null, list, z, z2);
    }
}
