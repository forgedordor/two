package com.android.vcard;

import android.accounts.Account;
import android.content.ContentProviderOperation;
import android.content.ContentResolver;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.android.vcard.VCardConstants;
import com.android.vcard.VCardUtils;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;
import defpackage.a;
import defpackage.eafx;
import defpackage.eaga;
import defpackage.eagb;
import defpackage.eagd;
import defpackage.eagg;
import defpackage.eagq;
import defpackage.eagx;
import defpackage.ejuf;
import defpackage.ejxk;
import defpackage.qyd;
import defpackage.qye;
import defpackage.qyf;
import defpackage.qyg;
import defpackage.qyl;
import defpackage.qym;
import defpackage.qyn;
import defpackage.qyo;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.regex.Matcher;

/* compiled from: PG */
/* loaded from: classes.dex */
public class VCardEntry {
    private static final int DEFAULT_ORGANIZATION_TYPE = 1;
    private static final int DEFAULT_QUEUE_INIT_CAPACITY = 10;
    private static final String LOG_TAG = "vCard";
    private static final List<String> sEmptyList;
    private static final Map<String, Integer> sImMap;
    private final Account mAccount;
    private List<AndroidCustomData> mAndroidCustomDataList;
    private AnniversaryData mAnniversary;
    private BirthdayData mBirthday;
    private List<VCardEntry> mChildren;
    private List<EmailData> mEmailList;
    private List<ImData> mImList;
    private final NameData mNameData;
    private List<NicknameData> mNicknameList;
    private List<NoteData> mNoteList;
    private List<OrganizationData> mOrganizationList;
    private List<PhoneData> mPhoneList;
    private List<PhotoData> mPhotoList;
    private List<PostalData> mPostalList;
    private List<SipData> mSipList;
    private List<Pair<String, String>> mUnknownXData;
    private final int mVCardType;
    private List<WebsiteData> mWebsiteList;
    private final qyn prefComparator;
    private final PriorityQueue<qyo> preferredEmailPQueue;
    private final PriorityQueue<qyo> preferredImPQueue;
    private final PriorityQueue<qyo> preferredOrganizationPQueue;
    private final PriorityQueue<qyo> preferredPhonePQueue;
    private final PriorityQueue<qyo> preferredPhotoPQueue;
    private final PriorityQueue<qyo> preferredPostalPQueue;
    private final PriorityQueue<qyo> preferredSipPQueue;

    /* compiled from: PG */
    public static class AndroidCustomData implements qym {
        private final List<String> mDataList;
        private final String mMimeType;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public AndroidCustomData(String str, List<String> list) {
            this.mMimeType = str;
            this.mDataList = list;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static AndroidCustomData constructAndroidCustomData(List<String> list) {
            List<String> listSubList;
            String str = null;
            if (list == null) {
                listSubList = null;
            } else if (list.size() < 2) {
                str = list.get(0);
                listSubList = null;
            } else {
                int iMin = Math.min(list.size(), 16);
                String str2 = list.get(0);
                listSubList = list.subList(1, iMin);
                str = str2;
            }
            return new AndroidCustomData(str, listSubList);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", this.mMimeType);
            int i2 = 0;
            while (i2 < this.mDataList.size()) {
                int i3 = i2 + 1;
                String str = this.mDataList.get(i2);
                if (!TextUtils.isEmpty(str)) {
                    builderNewInsert.withValue(a.g(i3, GroupManagementRequest.DATA_TAG), str);
                }
                i2 = i3;
            }
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AndroidCustomData)) {
                return false;
            }
            AndroidCustomData androidCustomData = (AndroidCustomData) obj;
            if (!TextUtils.equals(this.mMimeType, androidCustomData.mMimeType)) {
                return false;
            }
            List<String> list = this.mDataList;
            if (list == null) {
                return androidCustomData.mDataList == null;
            }
            int size = list.size();
            if (size != androidCustomData.mDataList.size()) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (!TextUtils.equals(this.mDataList.get(i), androidCustomData.mDataList.get(i))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public List<String> getDataList() {
            return this.mDataList;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public EntryLabel getEntryLabel() {
            return EntryLabel.ANDROID_CUSTOM;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getMimeType() {
            return this.mMimeType;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            String str = this.mMimeType;
            int iHashCode = str != null ? str.hashCode() : 0;
            List<String> list = this.mDataList;
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
                }
            }
            return iHashCode;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            List<String> list;
            return TextUtils.isEmpty(this.mMimeType) || (list = this.mDataList) == null || list.isEmpty();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            StringBuilder sb = new StringBuilder("android-custom: ");
            sb.append(this.mMimeType);
            sb.append(", data: ");
            List<String> list = this.mDataList;
            sb.append(list == null ? "null" : Arrays.toString(list.toArray()));
            return sb.toString();
        }
    }

    /* compiled from: PG */
    public static class AnniversaryData implements qym {
        private final String mAnniversary;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public AnniversaryData(String str) {
            this.mAnniversary = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/contact_event");
            builderNewInsert.withValue("data1", this.mAnniversary);
            builderNewInsert.withValue("data2", 1);
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AnniversaryData) {
                return TextUtils.equals(this.mAnniversary, ((AnniversaryData) obj).mAnniversary);
            }
            return false;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getAnniversary() {
            return this.mAnniversary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public EntryLabel getEntryLabel() {
            return EntryLabel.ANNIVERSARY;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            String str = this.mAnniversary;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mAnniversary);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return "anniversary: ".concat(String.valueOf(this.mAnniversary));
        }
    }

    /* compiled from: PG */
    public static class BirthdayData implements qym {
        private final String mBirthday;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public BirthdayData(String str) {
            this.mBirthday = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/contact_event");
            builderNewInsert.withValue("data1", this.mBirthday);
            builderNewInsert.withValue("data2", 3);
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BirthdayData) {
                return TextUtils.equals(this.mBirthday, ((BirthdayData) obj).mBirthday);
            }
            return false;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getBirthday() {
            return this.mBirthday;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public EntryLabel getEntryLabel() {
            return EntryLabel.BIRTHDAY;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            String str = this.mBirthday;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mBirthday);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return "birthday: ".concat(String.valueOf(this.mBirthday));
        }
    }

    /* compiled from: PG */
    public static class EmailData implements qym, qyo {
        private final int appearanceOrder;
        private final String mAddress;
        private boolean mIsPrimary;
        private final String mLabel;
        private final int mType;
        private int pref = 100;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public EmailData(String str, int i, String str2, boolean z, int i2) {
            this.mType = i;
            this.mAddress = str;
            this.mLabel = str2;
            this.mIsPrimary = z;
            this.appearanceOrder = i2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/email_v2");
            builderNewInsert.withValue("data2", Integer.valueOf(this.mType));
            if (this.mType == 0) {
                builderNewInsert.withValue("data3", this.mLabel);
            }
            builderNewInsert.withValue("data1", this.mAddress);
            if (this.mIsPrimary) {
                builderNewInsert.withValue("is_primary", 1);
            }
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EmailData)) {
                return false;
            }
            EmailData emailData = (EmailData) obj;
            return this.mType == emailData.mType && TextUtils.equals(this.mAddress, emailData.mAddress) && TextUtils.equals(this.mLabel, emailData.mLabel) && this.mIsPrimary == emailData.mIsPrimary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getAddress() {
            return this.mAddress;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getAppearanceOrder() {
            return this.appearanceOrder;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public final EntryLabel getEntryLabel() {
            return EntryLabel.EMAIL;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getLabel() {
            return this.mLabel;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getPref() {
            return this.pref;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int getType() {
            return this.mType;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            String str = this.mAddress;
            int iHashCode = str != null ? str.hashCode() : 0;
            int i = this.mType;
            String str2 = this.mLabel;
            return (((((i * 31) + iHashCode) * 31) + (str2 != null ? str2.hashCode() : 0)) * 31) + (true != this.mIsPrimary ? 1237 : 1231);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mAddress);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean isPrimary() {
            return this.mIsPrimary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setIsPrimary(boolean z) {
            this.mIsPrimary = z;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setPref(int i) {
            this.pref = i;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return String.format("type: %d, data: %s, label: %s, isPrimary: %s", Integer.valueOf(this.mType), this.mAddress, this.mLabel, Boolean.valueOf(this.mIsPrimary));
        }
    }

    /* compiled from: PG */
    public interface EntryElementIterator {
        boolean onElement(qym qymVar);

        void onElementGroupEnded();

        void onElementGroupStarted(EntryLabel entryLabel);

        void onIterationEnded();

        void onIterationStarted();
    }

    /* compiled from: PG */
    public enum EntryLabel {
        NAME,
        PHONE,
        EMAIL,
        POSTAL_ADDRESS,
        ORGANIZATION,
        IM,
        PHOTO,
        WEBSITE,
        SIP,
        NICKNAME,
        NOTE,
        BIRTHDAY,
        ANNIVERSARY,
        ANDROID_CUSTOM
    }

    /* compiled from: PG */
    public static class ImData implements qym, qyo {
        private final String address;
        private final int appearanceOrder;
        private final String customProtocol;
        private boolean isPrimary;
        private int pref = 100;
        private final int protocol;
        private final int type;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ImData(int i, String str, String str2, int i2, boolean z, int i3) {
            this.protocol = i;
            this.customProtocol = str;
            this.type = i2;
            this.address = str2;
            this.isPrimary = z;
            this.appearanceOrder = i3;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/im");
            builderNewInsert.withValue("data2", Integer.valueOf(this.type));
            builderNewInsert.withValue("data5", Integer.valueOf(this.protocol));
            builderNewInsert.withValue("data1", this.address);
            if (this.protocol == -1) {
                builderNewInsert.withValue("data6", this.customProtocol);
            }
            if (this.isPrimary) {
                builderNewInsert.withValue("is_primary", 1);
            }
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ImData)) {
                return false;
            }
            ImData imData = (ImData) obj;
            return this.type == imData.type && this.protocol == imData.protocol && TextUtils.equals(this.customProtocol, imData.customProtocol) && TextUtils.equals(this.address, imData.address) && this.isPrimary == imData.isPrimary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getAddress() {
            return this.address;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getAppearanceOrder() {
            return this.appearanceOrder;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getCustomProtocol() {
            return this.customProtocol;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public final EntryLabel getEntryLabel() {
            return EntryLabel.IM;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getPref() {
            return this.pref;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int getProtocol() {
            return this.protocol;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int getType() {
            return this.type;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            String str = this.customProtocol;
            int iHashCode = str != null ? str.hashCode() : 0;
            int i = this.type;
            int i2 = this.protocol;
            String str2 = this.address;
            return (((((((i * 31) + i2) * 31) + iHashCode) * 31) + (str2 != null ? str2.hashCode() : 0)) * 31) + (true != this.isPrimary ? 1237 : 1231);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.address);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean isPrimary() {
            return this.isPrimary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setIsPrimary(boolean z) {
            this.isPrimary = z;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setPref(int i) {
            this.pref = i;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return String.format("type: %d, protocol: %d, custom_protcol: %s, data: %s, isPrimary: %s", Integer.valueOf(this.type), Integer.valueOf(this.protocol), this.customProtocol, this.address, Boolean.valueOf(this.isPrimary));
        }
    }

    /* compiled from: PG */
    public static class NameData implements qym {
        public String displayName;
        private String mFamily;
        private String mFormatted;
        private String mGiven;
        private String mMiddle;
        private String mPhoneticFamily;
        private String mPhoneticGiven;
        private String mPhoneticMiddle;
        private String mPrefix;
        private String mSortString;
        private String mSuffix;
        private final PriorityQueue<qyo> preferredNamePQ = new PriorityQueue<>(10, new qyn());

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private void updateFormattedName() {
            if (this.preferredNamePQ.isEmpty()) {
                return;
            }
            this.mFormatted = ((qyd) this.preferredNamePQ.peek()).a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void addFormattedName(qyd qydVar) {
            this.preferredNamePQ.add(qydVar);
            updateFormattedName();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            boolean z;
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/name");
            if (!TextUtils.isEmpty(this.mGiven)) {
                builderNewInsert.withValue("data2", this.mGiven);
            }
            if (!TextUtils.isEmpty(this.mFamily)) {
                builderNewInsert.withValue("data3", this.mFamily);
            }
            if (!TextUtils.isEmpty(this.mMiddle)) {
                builderNewInsert.withValue("data5", this.mMiddle);
            }
            if (!TextUtils.isEmpty(this.mPrefix)) {
                builderNewInsert.withValue("data4", this.mPrefix);
            }
            if (!TextUtils.isEmpty(this.mSuffix)) {
                builderNewInsert.withValue("data6", this.mSuffix);
            }
            boolean z2 = true;
            if (TextUtils.isEmpty(this.mPhoneticGiven)) {
                z = false;
            } else {
                builderNewInsert.withValue("data7", this.mPhoneticGiven);
                z = true;
            }
            if (TextUtils.isEmpty(this.mPhoneticFamily)) {
                z2 = z;
            } else {
                builderNewInsert.withValue("data9", this.mPhoneticFamily);
            }
            if (!TextUtils.isEmpty(this.mPhoneticMiddle)) {
                builderNewInsert.withValue("data8", this.mPhoneticMiddle);
            } else if (!z2) {
                builderNewInsert.withValue("data7", this.mSortString);
            }
            builderNewInsert.withValue("data1", this.displayName);
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean emptyPhoneticStructuredName() {
            return TextUtils.isEmpty(this.mPhoneticFamily) && TextUtils.isEmpty(this.mPhoneticGiven) && TextUtils.isEmpty(this.mPhoneticMiddle);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean emptyStructuredName() {
            return TextUtils.isEmpty(this.mFamily) && TextUtils.isEmpty(this.mGiven) && TextUtils.isEmpty(this.mMiddle) && TextUtils.isEmpty(this.mPrefix) && TextUtils.isEmpty(this.mSuffix);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NameData)) {
                return false;
            }
            NameData nameData = (NameData) obj;
            return TextUtils.equals(this.mFamily, nameData.mFamily) && TextUtils.equals(this.mMiddle, nameData.mMiddle) && TextUtils.equals(this.mGiven, nameData.mGiven) && TextUtils.equals(this.mPrefix, nameData.mPrefix) && TextUtils.equals(this.mSuffix, nameData.mSuffix) && TextUtils.equals(this.mFormatted, nameData.mFormatted) && TextUtils.equals(this.mPhoneticFamily, nameData.mPhoneticFamily) && TextUtils.equals(this.mPhoneticMiddle, nameData.mPhoneticMiddle) && TextUtils.equals(this.mPhoneticGiven, nameData.mPhoneticGiven) && TextUtils.equals(this.mSortString, nameData.mSortString);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public final EntryLabel getEntryLabel() {
            return EntryLabel.NAME;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getFamily() {
            return this.mFamily;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getFormatted() {
            return this.mFormatted;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getGiven() {
            return this.mGiven;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getMiddle() {
            return this.mMiddle;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int getPreferredNamesCount() {
            return this.preferredNamePQ.size();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getPrefix() {
            return this.mPrefix;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getSortString() {
            return this.mSortString;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getSuffix() {
            return this.mSuffix;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            String[] strArr = {this.mFamily, this.mMiddle, this.mGiven, this.mPrefix, this.mSuffix, this.mFormatted, this.mPhoneticFamily, this.mPhoneticMiddle, this.mPhoneticGiven, this.mSortString};
            int iHashCode = 0;
            for (int i = 0; i < 10; i++) {
                String str = strArr[i];
                iHashCode = (iHashCode * 31) + (str != null ? str.hashCode() : 0);
            }
            return iHashCode;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mFamily) && TextUtils.isEmpty(this.mMiddle) && TextUtils.isEmpty(this.mGiven) && TextUtils.isEmpty(this.mPrefix) && TextUtils.isEmpty(this.mSuffix) && TextUtils.isEmpty(this.mFormatted) && TextUtils.isEmpty(this.mPhoneticFamily) && TextUtils.isEmpty(this.mPhoneticMiddle) && TextUtils.isEmpty(this.mPhoneticGiven) && TextUtils.isEmpty(this.mSortString);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void setFamily(String str) {
            this.mFamily = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void setGiven(String str) {
            this.mGiven = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void setMiddle(String str) {
            this.mMiddle = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void setPrefix(String str) {
            this.mPrefix = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void setSuffix(String str) {
            this.mSuffix = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return String.format("family: %s, given: %s, middle: %s, prefix: %s, suffix: %s", this.mFamily, this.mGiven, this.mMiddle, this.mPrefix, this.mSuffix);
        }
    }

    /* compiled from: PG */
    public static class NicknameData implements qym {
        private final String mNickname;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public NicknameData(String str) {
            this.mNickname = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/nickname");
            builderNewInsert.withValue("data2", 1);
            builderNewInsert.withValue("data1", this.mNickname);
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (obj instanceof NicknameData) {
                return TextUtils.equals(this.mNickname, ((NicknameData) obj).mNickname);
            }
            return false;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public EntryLabel getEntryLabel() {
            return EntryLabel.NICKNAME;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getNickname() {
            return this.mNickname;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            String str = this.mNickname;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mNickname);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return "nickname: ".concat(String.valueOf(this.mNickname));
        }
    }

    /* compiled from: PG */
    public static class NoteData implements qym {
        public final String mNote;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public NoteData(String str) {
            this.mNote = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/note");
            builderNewInsert.withValue("data1", this.mNote);
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof NoteData) {
                return TextUtils.equals(this.mNote, ((NoteData) obj).mNote);
            }
            return false;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public EntryLabel getEntryLabel() {
            return EntryLabel.NOTE;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getNote() {
            return this.mNote;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            String str = this.mNote;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mNote);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return "note: ".concat(String.valueOf(this.mNote));
        }
    }

    /* compiled from: PG */
    public static class OrganizationData implements qym, qyo {
        private final int appearanceOrder;
        private String departmentName;
        private boolean isPrimary;
        private String organizationName;
        private final String phoneticName;
        private int pref = 100;
        private String title;
        private final int type;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public OrganizationData(String str, String str2, String str3, String str4, int i, boolean z, int i2) {
            this.type = i;
            this.organizationName = str;
            this.departmentName = str2;
            this.title = str3;
            this.phoneticName = str4;
            this.isPrimary = z;
            this.appearanceOrder = i2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/organization");
            builderNewInsert.withValue("data2", Integer.valueOf(this.type));
            String str = this.organizationName;
            if (str != null) {
                builderNewInsert.withValue("data1", str);
            }
            String str2 = this.departmentName;
            if (str2 != null) {
                builderNewInsert.withValue("data5", str2);
            }
            String str3 = this.title;
            if (str3 != null) {
                builderNewInsert.withValue("data4", str3);
            }
            String str4 = this.phoneticName;
            if (str4 != null) {
                builderNewInsert.withValue("data8", str4);
            }
            if (this.isPrimary) {
                builderNewInsert.withValue("is_primary", 1);
            }
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OrganizationData)) {
                return false;
            }
            OrganizationData organizationData = (OrganizationData) obj;
            return this.type == organizationData.type && TextUtils.equals(this.organizationName, organizationData.organizationName) && TextUtils.equals(this.departmentName, organizationData.departmentName) && TextUtils.equals(this.title, organizationData.title) && this.isPrimary == organizationData.isPrimary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getAppearanceOrder() {
            return this.appearanceOrder;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getDepartmentName() {
            return this.departmentName;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public final EntryLabel getEntryLabel() {
            return EntryLabel.ORGANIZATION;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getFormattedString() {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(this.organizationName)) {
                sb.append(this.organizationName);
            }
            if (!TextUtils.isEmpty(this.departmentName)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(this.departmentName);
            }
            if (!TextUtils.isEmpty(this.title)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(this.title);
            }
            return sb.toString();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getOrganizationName() {
            return this.organizationName;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getPhoneticName() {
            return this.phoneticName;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getPref() {
            return this.pref;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getTitle() {
            return this.title;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int getType() {
            return this.type;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            String str = this.organizationName;
            int iHashCode = str != null ? str.hashCode() : 0;
            int i = this.type;
            String str2 = this.departmentName;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            int i2 = (i * 31) + iHashCode;
            String str3 = this.title;
            return (((((i2 * 31) + iHashCode2) * 31) + (str3 != null ? str3.hashCode() : 0)) * 31) + (true != this.isPrimary ? 1237 : 1231);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.organizationName) && TextUtils.isEmpty(this.departmentName) && TextUtils.isEmpty(this.title) && TextUtils.isEmpty(this.phoneticName);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean isPrimary() {
            return this.isPrimary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setIsPrimary(boolean z) {
            this.isPrimary = z;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setPref(int i) {
            this.pref = i;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return String.format("type: %d, organization: %s, department: %s, title: %s, isPrimary: %s", Integer.valueOf(this.type), this.organizationName, this.departmentName, this.title, Boolean.valueOf(this.isPrimary));
        }
    }

    /* compiled from: PG */
    public static class PhoneData implements qym, qyo {
        private final int appearanceOrder;
        private boolean mIsPrimary;
        private final String mLabel;
        private final String mNumber;
        private final int mType;
        private int pref = 100;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public PhoneData(String str, int i, String str2, boolean z, int i2) {
            this.mNumber = str;
            this.mType = i;
            this.mLabel = str2;
            this.mIsPrimary = z;
            this.appearanceOrder = i2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/phone_v2");
            builderNewInsert.withValue("data2", Integer.valueOf(this.mType));
            if (this.mType == 0) {
                builderNewInsert.withValue("data3", this.mLabel);
            }
            builderNewInsert.withValue("data1", this.mNumber);
            if (this.mIsPrimary) {
                builderNewInsert.withValue("is_primary", 1);
            }
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PhoneData)) {
                return false;
            }
            PhoneData phoneData = (PhoneData) obj;
            return this.mType == phoneData.mType && TextUtils.equals(this.mNumber, phoneData.mNumber) && TextUtils.equals(this.mLabel, phoneData.mLabel) && this.mIsPrimary == phoneData.mIsPrimary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getAppearanceOrder() {
            return this.appearanceOrder;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public final EntryLabel getEntryLabel() {
            return EntryLabel.PHONE;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getLabel() {
            return this.mLabel;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getNumber() {
            return this.mNumber;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getPref() {
            return this.pref;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int getType() {
            return this.mType;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            String str = this.mNumber;
            int iHashCode = str != null ? str.hashCode() : 0;
            int i = this.mType;
            String str2 = this.mLabel;
            return (((((i * 31) + iHashCode) * 31) + (str2 != null ? str2.hashCode() : 0)) * 31) + (true != this.mIsPrimary ? 1237 : 1231);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mNumber);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean isPrimary() {
            return this.mIsPrimary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setIsPrimary(boolean z) {
            this.mIsPrimary = z;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setPref(int i) {
            this.pref = i;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return String.format("type: %d, data: %s, label: %s, isPrimary: %s", Integer.valueOf(this.mType), this.mNumber, this.mLabel, Boolean.valueOf(this.mIsPrimary));
        }
    }

    /* compiled from: PG */
    public static class PhotoData implements qym, qyo {
        private final int appearanceOrder;
        private final byte[] bytes;
        private final String format;
        private boolean isPrimary;
        private Integer hashCode = null;
        private int pref = 100;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public PhotoData(String str, byte[] bArr, boolean z, int i) {
            this.format = str;
            this.bytes = bArr;
            this.isPrimary = z;
            this.appearanceOrder = i;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/photo");
            builderNewInsert.withValue("data15", this.bytes);
            if (this.isPrimary) {
                builderNewInsert.withValue("is_primary", 1);
            }
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PhotoData)) {
                return false;
            }
            PhotoData photoData = (PhotoData) obj;
            return TextUtils.equals(this.format, photoData.format) && Arrays.equals(this.bytes, photoData.bytes) && this.isPrimary == photoData.isPrimary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getAppearanceOrder() {
            return this.appearanceOrder;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public byte[] getBytes() {
            return this.bytes;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public final EntryLabel getEntryLabel() {
            return EntryLabel.PHOTO;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getFormat() {
            return this.format;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getPref() {
            return this.pref;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            Integer num = this.hashCode;
            if (num != null) {
                return num.intValue();
            }
            String str = this.format;
            int iHashCode = str != null ? str.hashCode() : 0;
            byte[] bArr = this.bytes;
            int i = iHashCode * 31;
            if (bArr != null) {
                for (byte b : bArr) {
                    i += b;
                }
            }
            int i2 = (i * 31) + (true != this.isPrimary ? 1237 : 1231);
            this.hashCode = Integer.valueOf(i2);
            return i2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            byte[] bArr = this.bytes;
            return bArr == null || bArr.length == 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean isPrimary() {
            return this.isPrimary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setIsPrimary(boolean z) {
            this.isPrimary = z;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setPref(int i) {
            this.pref = i;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return String.format("format: %s: size: %d, isPrimary: %s", this.format, Integer.valueOf(this.bytes.length), Boolean.valueOf(this.isPrimary));
        }
    }

    /* compiled from: PG */
    public static class PostalData implements qym, qyo {
        private static final int ADDR_MAX_DATA_SIZE = 7;
        private final int appearanceOrder;
        private final String mCountry;
        private final String mExtendedAddress;
        private boolean mIsPrimary;
        private final String mLabel;
        private final String mLocalty;
        private final String mPobox;
        private final String mPostalCode;
        private final String mRegion;
        private final String mStreet;
        private final int mType;
        private final int mVCardType;
        private int pref = 100;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public PostalData(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, boolean z, int i2, int i3) {
            this.mType = i;
            this.mPobox = str;
            this.mExtendedAddress = str2;
            this.mStreet = str3;
            this.mLocalty = str4;
            this.mRegion = str5;
            this.mPostalCode = str6;
            this.mCountry = str7;
            this.mLabel = str8;
            this.mIsPrimary = z;
            this.mVCardType = i2;
            this.appearanceOrder = i3;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static PostalData constructPostalData(List<String> list, int i, String str, boolean z, int i2, int i3) {
            String[] strArr = new String[7];
            int size = list.size();
            if (size > 7) {
                size = 7;
            }
            Iterator<String> it = list.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                strArr[i4] = it.next();
                i4++;
                if (i4 >= size) {
                    break;
                }
            }
            while (i4 < 7) {
                strArr[i4] = null;
                i4++;
            }
            return new PostalData(strArr[0], strArr[1], strArr[2], strArr[3], strArr[4], strArr[5], strArr[6], i, str, z, i2, i3);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            String str;
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/postal-address_v2");
            builderNewInsert.withValue("data2", Integer.valueOf(this.mType));
            if (this.mType == 0) {
                builderNewInsert.withValue("data3", this.mLabel);
            }
            if (TextUtils.isEmpty(this.mStreet)) {
                str = TextUtils.isEmpty(this.mExtendedAddress) ? null : this.mExtendedAddress;
            } else if (TextUtils.isEmpty(this.mExtendedAddress)) {
                str = this.mStreet;
            } else {
                str = this.mStreet + " " + this.mExtendedAddress;
            }
            builderNewInsert.withValue("data5", this.mPobox);
            builderNewInsert.withValue("data4", str);
            builderNewInsert.withValue("data7", this.mLocalty);
            builderNewInsert.withValue("data8", this.mRegion);
            builderNewInsert.withValue("data9", this.mPostalCode);
            builderNewInsert.withValue("data10", this.mCountry);
            builderNewInsert.withValue("data1", getFormattedAddress());
            if (this.mIsPrimary) {
                builderNewInsert.withValue("is_primary", 1);
            }
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PostalData)) {
                return false;
            }
            PostalData postalData = (PostalData) obj;
            int i = this.mType;
            return i == postalData.mType && (i != 0 || TextUtils.equals(this.mLabel, postalData.mLabel)) && this.mIsPrimary == postalData.mIsPrimary && TextUtils.equals(this.mPobox, postalData.mPobox) && TextUtils.equals(this.mExtendedAddress, postalData.mExtendedAddress) && TextUtils.equals(this.mStreet, postalData.mStreet) && TextUtils.equals(this.mLocalty, postalData.mLocalty) && TextUtils.equals(this.mRegion, postalData.mRegion) && TextUtils.equals(this.mPostalCode, postalData.mPostalCode) && TextUtils.equals(this.mCountry, postalData.mCountry);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getAppearanceOrder() {
            return this.appearanceOrder;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getCountry() {
            return this.mCountry;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public final EntryLabel getEntryLabel() {
            return EntryLabel.POSTAL_ADDRESS;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getExtendedAddress() {
            return this.mExtendedAddress;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getFormattedAddress() {
            StringBuilder sb = new StringBuilder();
            String[] strArr = {this.mPobox, this.mExtendedAddress, this.mStreet, this.mLocalty, this.mRegion, this.mPostalCode, this.mCountry};
            boolean z = true;
            if (VCardConfig.isJapaneseDevice(this.mVCardType)) {
                for (int i = 6; i >= 0; i--) {
                    String str = strArr[i];
                    if (!TextUtils.isEmpty(str)) {
                        if (!z) {
                            sb.append(' ');
                        }
                        sb.append(str);
                        z = false;
                    }
                }
            } else {
                for (int i2 = 0; i2 < 7; i2++) {
                    String str2 = strArr[i2];
                    if (!TextUtils.isEmpty(str2)) {
                        if (!z) {
                            sb.append(' ');
                        }
                        sb.append(str2);
                        z = false;
                    }
                }
            }
            return sb.toString().trim();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getLabel() {
            return this.mLabel;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getLocalty() {
            return this.mLocalty;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getPobox() {
            return this.mPobox;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getPostalCode() {
            return this.mPostalCode;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getPref() {
            return this.pref;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getRegion() {
            return this.mRegion;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getStreet() {
            return this.mStreet;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int getType() {
            return this.mType;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            String str = this.mLabel;
            int iHashCode = str != null ? str.hashCode() : 0;
            int i = this.mType;
            int i2 = true != this.mIsPrimary ? 1237 : 1231;
            int i3 = (i * 31) + iHashCode;
            String[] strArr = {this.mPobox, this.mExtendedAddress, this.mStreet, this.mLocalty, this.mRegion, this.mPostalCode, this.mCountry};
            int iHashCode2 = (i3 * 31) + i2;
            for (int i4 = 0; i4 < 7; i4++) {
                String str2 = strArr[i4];
                iHashCode2 = (iHashCode2 * 31) + (str2 != null ? str2.hashCode() : 0);
            }
            return iHashCode2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mPobox) && TextUtils.isEmpty(this.mExtendedAddress) && TextUtils.isEmpty(this.mStreet) && TextUtils.isEmpty(this.mLocalty) && TextUtils.isEmpty(this.mRegion) && TextUtils.isEmpty(this.mPostalCode) && TextUtils.isEmpty(this.mCountry);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean isPrimary() {
            return this.mIsPrimary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setIsPrimary(boolean z) {
            this.mIsPrimary = z;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setPref(int i) {
            this.pref = i;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return String.format("type: %d, label: %s, isPrimary: %s, pobox: %s, extendedAddress: %s, street: %s, localty: %s, region: %s, postalCode %s, country: %s", Integer.valueOf(this.mType), this.mLabel, Boolean.valueOf(this.mIsPrimary), this.mPobox, this.mExtendedAddress, this.mStreet, this.mLocalty, this.mRegion, this.mPostalCode, this.mCountry);
        }
    }

    /* compiled from: PG */
    public static class SipData implements qym, qyo {
        private final String address;
        private final int appearanceOrder;
        private boolean isPrimary;
        private final String label;
        private int pref = 100;
        private final int type;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public SipData(String str, int i, String str2, boolean z, int i2) {
            this.address = str.startsWith("sip:") ? str.substring(4) : str;
            this.type = i;
            this.label = str2;
            this.isPrimary = z;
            this.appearanceOrder = i2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/sip_address");
            builderNewInsert.withValue("data1", this.address);
            builderNewInsert.withValue("data2", Integer.valueOf(this.type));
            if (this.type == 0) {
                builderNewInsert.withValue("data3", this.label);
            }
            if (this.isPrimary) {
                builderNewInsert.withValue("is_primary", true);
            }
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SipData)) {
                return false;
            }
            SipData sipData = (SipData) obj;
            return this.type == sipData.type && TextUtils.equals(this.label, sipData.label) && TextUtils.equals(this.address, sipData.address) && this.isPrimary == sipData.isPrimary;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getAddress() {
            return this.address;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getAppearanceOrder() {
            return this.appearanceOrder;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public EntryLabel getEntryLabel() {
            return EntryLabel.SIP;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getLabel() {
            return this.label;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public int getPref() {
            return this.pref;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int getType() {
            return this.type;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            String str = this.label;
            int iHashCode = str != null ? str.hashCode() : 0;
            int i = this.type;
            String str2 = this.address;
            return (((((i * 31) + iHashCode) * 31) + (str2 != null ? str2.hashCode() : 0)) * 31) + (true != this.isPrimary ? 1237 : 1231);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.address);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setIsPrimary(boolean z) {
            this.isPrimary = z;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qyo
        public void setPref(int i) {
            this.pref = i;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return "sip: ".concat(String.valueOf(this.address));
        }
    }

    /* compiled from: PG */
    public static class WebsiteData implements qym {
        private final String mWebsite;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public WebsiteData(String str) {
            this.mWebsite = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public void constructInsertOperation(List<ContentProviderOperation> list, int i) {
            ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
            builderNewInsert.withValueBackReference("raw_contact_id", i);
            builderNewInsert.withValue("mimetype", "vnd.android.cursor.item/website");
            builderNewInsert.withValue("data1", this.mWebsite);
            builderNewInsert.withValue("data2", 1);
            list.add(builderNewInsert.build());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof WebsiteData) {
                return TextUtils.equals(this.mWebsite, ((WebsiteData) obj).mWebsite);
            }
            return false;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public EntryLabel getEntryLabel() {
            return EntryLabel.WEBSITE;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String getWebsite() {
            return this.mWebsite;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int hashCode() {
            String str = this.mWebsite;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.qym
        public boolean isEmpty() {
            return TextUtils.isEmpty(this.mWebsite);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String toString() {
            return "website: ".concat(String.valueOf(this.mWebsite));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        HashMap map = new HashMap();
        sImMap = map;
        map.put(VCardConstants.PROPERTY_X_AIM, 0);
        map.put(VCardConstants.PROPERTY_X_MSN, 1);
        map.put(VCardConstants.PROPERTY_X_YAHOO, 2);
        map.put(VCardConstants.PROPERTY_X_ICQ, 6);
        map.put(VCardConstants.PROPERTY_X_JABBER, 7);
        map.put(VCardConstants.PROPERTY_X_SKYPE_USERNAME, 3);
        map.put(VCardConstants.PROPERTY_X_GOOGLE_TALK, 5);
        map.put(VCardConstants.ImportOnly.PROPERTY_X_GOOGLE_TALK_WITH_SPACE, 5);
        sEmptyList = DesugarCollections.unmodifiableList(new ArrayList(0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardEntry() {
        this(-1073741824);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private EmailData addEmail(int i, String str, String str2, boolean z) {
        if (this.mEmailList == null) {
            this.mEmailList = new ArrayList();
        }
        EmailData emailData = new EmailData(str, i, str2, z, this.mEmailList.size());
        this.mEmailList.add(emailData);
        return emailData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ImData addIm(int i, String str, String str2, int i2, boolean z) {
        if (this.mImList == null) {
            this.mImList = new ArrayList();
        }
        ImData imData = new ImData(i, str, str2, i2, z, this.mImList.size());
        this.mImList.add(imData);
        return imData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void addNewOrganization(String str, String str2, String str3, String str4, int i, boolean z, Integer num) {
        if (this.mOrganizationList == null) {
            this.mOrganizationList = new ArrayList();
        }
        OrganizationData organizationData = new OrganizationData(str, str2, str3, str4, i, z, this.mOrganizationList.size());
        this.mOrganizationList.add(organizationData);
        if (!VCardConfig.isVersion40(this.mVCardType) || num == null) {
            return;
        }
        organizationData.setPref(num.intValue());
        this.preferredOrganizationPQueue.add(organizationData);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void addNickName(String str) {
        if (this.mNicknameList == null) {
            this.mNicknameList = new ArrayList();
        }
        this.mNicknameList.add(new NicknameData(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void addNote(String str) {
        if (this.mNoteList == null) {
            this.mNoteList = new ArrayList(1);
        }
        this.mNoteList.add(new NoteData(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private PhoneData addPhone(int i, String str, String str2, boolean z) {
        if (this.mPhoneList == null) {
            this.mPhoneList = new ArrayList();
        }
        StringBuilder sb = new StringBuilder();
        String strTrim = str.trim();
        if (i != 6 && !VCardConfig.refrainPhoneNumberFormatting(this.mVCardType)) {
            int length = strTrim.length();
            int i2 = 0;
            boolean z2 = false;
            while (i2 < length) {
                char cCharAt = strTrim.charAt(i2);
                if (cCharAt == 'p' || cCharAt == 'P') {
                    sb.append(',');
                } else if (cCharAt == 'w' || cCharAt == 'W') {
                    sb.append(';');
                } else {
                    if (cCharAt >= '0' && cCharAt <= '9') {
                        sb.append(cCharAt);
                    } else if (i2 == 0) {
                        if (cCharAt == '+') {
                            i2 = 0;
                            sb.append(cCharAt);
                        } else {
                            i2 = 0;
                        }
                    }
                    i2++;
                }
                z2 = true;
                i2++;
            }
            if (z2) {
                strTrim = sb.toString();
            } else {
                strTrim = VCardUtils.PhoneNumberUtilsPort.formatNumber(sb.toString(), VCardUtils.getPhoneNumberFormat(this.mVCardType));
            }
        }
        PhoneData phoneData = new PhoneData(strTrim, i, str2, z, this.mPhoneList.size());
        this.mPhoneList.add(phoneData);
        return phoneData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private PhotoData addPhotoBytes(String str, byte[] bArr, boolean z) {
        if (this.mPhotoList == null) {
            this.mPhotoList = new ArrayList(1);
        }
        PhotoData photoData = new PhotoData(str, bArr, z, this.mPhotoList.size());
        this.mPhotoList.add(photoData);
        return photoData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private PostalData addPostal(int i, List<String> list, String str, boolean z) {
        if (this.mPostalList == null) {
            this.mPostalList = new ArrayList(0);
        }
        PostalData postalDataConstructPostalData = PostalData.constructPostalData(list, i, str, z, this.mVCardType, this.mPostalList.size());
        this.mPostalList.add(postalDataConstructPostalData);
        return postalDataConstructPostalData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private SipData addSip(String str, int i, String str2, boolean z) {
        if (this.mSipList == null) {
            this.mSipList = new ArrayList();
        }
        SipData sipData = new SipData(str, i, str2, z, this.mSipList.size());
        this.mSipList.add(sipData);
        return sipData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static VCardEntry buildFromResolver(ContentResolver contentResolver, Uri uri) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private String buildSinglePhoneticNameFromSortAsParam(Map<String, Collection<String>> map) {
        Collection<String> collection = map.get(VCardConstants.PARAM_SORT_AS);
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        if (collection.size() > 1) {
            Log.w("vCard", "Incorrect multiple SORT_AS parameters detected: ".concat(String.valueOf(Arrays.toString(collection.toArray()))));
        }
        List<String> listConstructListFromValue = VCardUtils.constructListFromValue(collection.iterator().next(), this.mVCardType);
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = listConstructListFromValue.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private String constructDisplayName() {
        String formattedString;
        if (!TextUtils.isEmpty(this.mNameData.mFormatted)) {
            formattedString = this.mNameData.mFormatted;
        } else if (!this.mNameData.emptyStructuredName()) {
            int i = this.mVCardType;
            NameData nameData = this.mNameData;
            formattedString = VCardUtils.constructNameFromElements(i, nameData.mFamily, nameData.mMiddle, nameData.mGiven, nameData.mPrefix, nameData.mSuffix);
        } else if (this.mNameData.emptyPhoneticStructuredName()) {
            List<EmailData> list = this.mEmailList;
            if (list == null || list.isEmpty()) {
                List<PhoneData> list2 = this.mPhoneList;
                if (list2 == null || list2.isEmpty()) {
                    List<PostalData> list3 = this.mPostalList;
                    if (list3 == null || list3.isEmpty()) {
                        List<OrganizationData> list4 = this.mOrganizationList;
                        formattedString = (list4 == null || list4.isEmpty()) ? null : this.mOrganizationList.get(0).getFormattedString();
                    } else {
                        formattedString = this.mPostalList.get(0).getFormattedAddress();
                    }
                } else {
                    formattedString = this.mPhoneList.get(0).mNumber;
                }
            } else {
                formattedString = this.mEmailList.get(0).mAddress;
            }
        } else {
            int i2 = this.mVCardType;
            NameData nameData2 = this.mNameData;
            formattedString = VCardUtils.constructNameFromElements(i2, nameData2.mPhoneticFamily, nameData2.mPhoneticMiddle, nameData2.mPhoneticGiven);
        }
        return formattedString == null ? "" : formattedString;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private Integer getPrefValue(Map<String, Collection<String>> map) {
        Collection<String> collection = map.get("PREF");
        if (collection != null) {
            if (collection.size() > 1) {
                Log.w("vCard", "Incorrect multiple PREF parameters detected: ".concat(String.valueOf(Arrays.toString(collection.toArray()))));
            }
            String next = collection.iterator().next();
            try {
                return Integer.valueOf(Integer.parseInt(next));
            } catch (NumberFormatException unused) {
                Log.w("vCard", "Incorrect value of PREF parameter: ".concat(String.valueOf(next)));
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void handleAndroidCustomProperty(List<String> list) {
        if (this.mAndroidCustomDataList == null) {
            this.mAndroidCustomDataList = new ArrayList();
        }
        this.mAndroidCustomDataList.add(AndroidCustomData.constructAndroidCustomData(list));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0019, code lost:
    
        if (r6 != 5) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void handleNProperty(List<String> list, Map<String, Collection<String>> map) {
        int size;
        tryHandleSortAsName(map);
        if (list == null || (size = list.size()) <= 0) {
            return;
        }
        if (size > 5) {
            this.mNameData.mSuffix = list.get(4);
            this.mNameData.mPrefix = list.get(3);
            this.mNameData.mMiddle = list.get(2);
            this.mNameData.mGiven = list.get(1);
        } else if (size == 2) {
            this.mNameData.mGiven = list.get(1);
        } else {
            if (size != 3) {
                if (size != 4) {
                }
                this.mNameData.mPrefix = list.get(3);
            }
            this.mNameData.mMiddle = list.get(2);
            this.mNameData.mGiven = list.get(1);
        }
        this.mNameData.mFamily = list.get(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void handleOrgValue(int i, List<String> list, Map<String, Collection<String>> map, boolean z, Integer num) {
        String str;
        String str2;
        String string;
        List<OrganizationData> list2;
        String strBuildSinglePhoneticNameFromSortAsParam = buildSinglePhoneticNameFromSortAsParam(map);
        if (list == null) {
            list = sEmptyList;
        }
        int size = list.size();
        if (size == 0) {
            str = "";
        } else {
            if (size != 1) {
                String str3 = list.get(0);
                StringBuilder sb = new StringBuilder();
                for (int i2 = 1; i2 < size; i2++) {
                    if (i2 > 1) {
                        sb.append(' ');
                    }
                    sb.append(list.get(i2));
                }
                string = sb.toString();
                str2 = str3;
                list2 = this.mOrganizationList;
                if (list2 != null) {
                    addNewOrganization(str2, string, null, strBuildSinglePhoneticNameFromSortAsParam, i, z, num);
                    return;
                }
                for (OrganizationData organizationData : list2) {
                    if (organizationData.organizationName == null && organizationData.departmentName == null) {
                        organizationData.organizationName = str2;
                        organizationData.departmentName = string;
                        organizationData.isPrimary = z;
                        if (num != null) {
                            organizationData.pref = num.intValue();
                            return;
                        }
                        return;
                    }
                }
                addNewOrganization(str2, string, null, strBuildSinglePhoneticNameFromSortAsParam, i, z, num);
                return;
            }
            str = list.get(0);
        }
        str2 = str;
        string = null;
        list2 = this.mOrganizationList;
        if (list2 != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void handlePhoneticNameFromSound(List<String> list) {
        int size;
        if (TextUtils.isEmpty(this.mNameData.mPhoneticFamily) && TextUtils.isEmpty(this.mNameData.mPhoneticMiddle) && TextUtils.isEmpty(this.mNameData.mPhoneticGiven) && list != null && (size = list.size()) > 0) {
            if (size > 3) {
                size = 3;
            }
            if (list.get(0).length() > 0) {
                for (int i = 1; i < size; i++) {
                    if (list.get(i).length() <= 0) {
                    }
                }
                List listI = ejxk.b(' ').i(list.get(0));
                int size2 = listI.size();
                if (size2 == 3) {
                    this.mNameData.mPhoneticFamily = (String) listI.get(0);
                    this.mNameData.mPhoneticMiddle = (String) listI.get(1);
                    this.mNameData.mPhoneticGiven = (String) listI.get(2);
                    return;
                } else if (size2 != 2) {
                    this.mNameData.mPhoneticGiven = list.get(0);
                    return;
                } else {
                    this.mNameData.mPhoneticFamily = (String) listI.get(0);
                    this.mNameData.mPhoneticGiven = (String) listI.get(1);
                    return;
                }
            }
            if (size == 2) {
                this.mNameData.mPhoneticGiven = list.get(1);
            } else if (size == 3) {
                this.mNameData.mPhoneticMiddle = list.get(2);
                this.mNameData.mPhoneticGiven = list.get(1);
            }
            this.mNameData.mPhoneticFamily = list.get(0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void handlePhoto(VCardProperty vCardProperty) {
        byte[] byteValue = vCardProperty.getByteValue();
        Map<String, Collection<String>> parameterMap = vCardProperty.getParameterMap();
        Collection<String> collection = parameterMap.get(VCardConstants.PARAM_VALUE);
        if (collection == null || !collection.contains(VCardConstants.PROPERTY_URL)) {
            Collection<String> collection2 = parameterMap.get(VCardConstants.PARAM_TYPE);
            String str = null;
            boolean z = false;
            if (collection2 != null) {
                for (String str2 : collection2) {
                    if ("PREF".equals(str2)) {
                        z = true;
                    } else if (str == null) {
                        str = str2;
                    }
                }
            }
            addPhotoBytes(str, byteValue, z);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void handlePrefParameter(Map<String, Collection<String>> map, qyo qyoVar, PriorityQueue<qyo> priorityQueue) {
        Integer prefValue = getPrefValue(map);
        if (prefValue != null) {
            qyoVar.setPref(prefValue.intValue());
            priorityQueue.add(qyoVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void handleSipCase(String str, Map<String, Collection<String>> map) {
        boolean z;
        Collection<String> collection = map.get(VCardConstants.PARAM_TYPE);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("sip:")) {
            str = str.substring(4);
            if (str.length() == 0) {
                return;
            }
        }
        int i = -1;
        String strSubstring = null;
        if (collection != null) {
            z = false;
            for (String str2 : collection) {
                String strD = ejuf.d(str2);
                int i2 = 1;
                if (strD.equals("PREF")) {
                    z = true;
                } else {
                    if (!strD.equals(VCardConstants.PARAM_TYPE_HOME)) {
                        i2 = 2;
                        if (!strD.equals(VCardConstants.PARAM_TYPE_WORK)) {
                            if (i < 0) {
                                strSubstring = strD.startsWith("X-") ? str2.substring(2) : str2;
                                i = 0;
                            }
                        }
                    }
                    i = i2;
                }
            }
        } else {
            z = false;
        }
        if (i < 0) {
            i = 3;
        }
        if (VCardConfig.isVersion40(this.mVCardType)) {
            handlePrefParameter(map, addSip(str, i, strSubstring, false), this.preferredSipPQueue);
        } else {
            addSip(str, i, strSubstring, z);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void handleTitleValue(String str) {
        List<OrganizationData> list = this.mOrganizationList;
        if (list == null) {
            addNewOrganization(null, null, str, null, 1, false, null);
            return;
        }
        for (OrganizationData organizationData : list) {
            if (organizationData.title == null) {
                organizationData.title = str;
                return;
            }
        }
        addNewOrganization(null, null, str, null, 1, false, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void handleUriPhoto(VCardProperty vCardProperty) {
        Map<String, Collection<String>> parameterMap = vCardProperty.getParameterMap();
        qyl dataUri = vCardProperty.getDataUri();
        if (dataUri != null) {
            handlePrefParameter(parameterMap, addPhotoBytes(dataUri.b, dataUri.c, false), this.preferredPhotoPQueue);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public void iterateAllPreferredElements() {
        setIsPrimaryForUniquePreferredElement(this.preferredPhonePQueue);
        setIsPrimaryForUniquePreferredElement(this.preferredEmailPQueue);
        setIsPrimaryForUniquePreferredElement(this.preferredPostalPQueue);
        setIsPrimaryForUniquePreferredElement(this.preferredOrganizationPQueue);
        setIsPrimaryForUniquePreferredElement(this.preferredImPQueue);
        setIsPrimaryForUniquePreferredElement(this.preferredPhotoPQueue);
        setIsPrimaryForUniquePreferredElement(this.preferredSipPQueue);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void iterateOneList(List<? extends qym> list, EntryElementIterator entryElementIterator) {
        if (list == null || list.isEmpty()) {
            return;
        }
        entryElementIterator.onElementGroupStarted(list.get(0).getEntryLabel());
        Iterator<? extends qym> it = list.iterator();
        while (it.hasNext()) {
            entryElementIterator.onElement(it.next());
        }
        entryElementIterator.onElementGroupEnded();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private String listToString(List<String> list) {
        int size = list.size();
        if (size <= 1) {
            return size == 1 ? list.get(0) : "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(";");
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void setIsPrimaryForUniquePreferredElement(PriorityQueue<qyo> priorityQueue) {
        if (priorityQueue.isEmpty()) {
            return;
        }
        priorityQueue.peek().setIsPrimary(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
    
        if (r0 != 3) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void tryHandleSortAsName(Map<String, Collection<String>> map) {
        Collection<String> collection;
        if ((VCardConfig.isVersion30(this.mVCardType) && (!TextUtils.isEmpty(this.mNameData.mPhoneticFamily) || !TextUtils.isEmpty(this.mNameData.mPhoneticMiddle) || !TextUtils.isEmpty(this.mNameData.mPhoneticGiven))) || (collection = map.get(VCardConstants.PARAM_SORT_AS)) == null || collection.isEmpty()) {
            return;
        }
        if (collection.size() > 1) {
            Log.w("vCard", "Incorrect multiple SORT_AS parameters detected: ".concat(String.valueOf(Arrays.toString(collection.toArray()))));
        }
        List<String> listConstructListFromValue = VCardUtils.constructListFromValue(collection.iterator().next(), this.mVCardType);
        int size = listConstructListFromValue.size();
        if (size > 3) {
            this.mNameData.mPhoneticMiddle = listConstructListFromValue.get(2);
            this.mNameData.mPhoneticGiven = listConstructListFromValue.get(1);
        } else if (size == 2) {
            this.mNameData.mPhoneticGiven = listConstructListFromValue.get(1);
        }
        this.mNameData.mPhoneticFamily = listConstructListFromValue.get(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addChild(VCardEntry vCardEntry) {
        if (this.mChildren == null) {
            this.mChildren = new ArrayList();
        }
        this.mChildren.add(vCardEntry);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0548 A[Catch: eaga -> 0x058a, TryCatch #1 {eaga -> 0x058a, blocks: (B:164:0x027c, B:166:0x0287, B:168:0x028f, B:190:0x02e5, B:192:0x02ed, B:193:0x02f0, B:195:0x02f6, B:197:0x02fa, B:208:0x034a, B:210:0x0352, B:211:0x0359, B:213:0x035f, B:215:0x0366, B:217:0x036c, B:220:0x0379, B:221:0x0381, B:222:0x0382, B:224:0x038e, B:226:0x039c, B:228:0x03a3, B:230:0x03a9, B:231:0x03b9, B:232:0x03bc, B:235:0x03c6, B:237:0x03cd, B:238:0x03ce, B:249:0x03ff, B:254:0x0418, B:256:0x041e, B:258:0x0424, B:272:0x047a, B:276:0x0485, B:283:0x04a1, B:287:0x04ac, B:289:0x04b5, B:291:0x04bb, B:292:0x04c0, B:294:0x04c8, B:296:0x04ce, B:299:0x04d4, B:300:0x04d8, B:302:0x04e8, B:304:0x04f0, B:308:0x04f8, B:310:0x050d, B:312:0x0511, B:313:0x051e, B:314:0x0538, B:315:0x0540, B:316:0x0541, B:317:0x0547, B:318:0x0548, B:319:0x054f, B:261:0x042e, B:263:0x043c, B:266:0x0443, B:267:0x044e, B:268:0x044f, B:269:0x046e, B:253:0x0411, B:270:0x0473, B:242:0x03de, B:244:0x03e9, B:246:0x03ef, B:320:0x0550, B:321:0x0558, B:324:0x055c, B:325:0x0565, B:326:0x0566, B:327:0x056e, B:198:0x0302, B:200:0x0310, B:202:0x0328, B:203:0x0330, B:205:0x033c, B:207:0x0347, B:182:0x02c3, B:184:0x02c9, B:186:0x02d5, B:328:0x056f, B:329:0x0577, B:173:0x02a6, B:176:0x02af, B:178:0x02b7, B:179:0x02bc, B:330:0x0578, B:331:0x0580, B:332:0x0581, B:333:0x0589, B:239:0x03d8), top: B:458:0x027c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x05a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addProperty(VCardProperty vCardProperty) throws eaga, NumberFormatException {
        int i;
        String strSubstring;
        boolean z;
        String string;
        int iIntValue;
        eagb eagbVarA;
        eagg eaggVar;
        String strSubstring2;
        CharSequence charSequenceSubSequence;
        int i2;
        int iJ;
        eagd eagdVarB;
        StringBuilder sb;
        String string2;
        int i3;
        boolean z2;
        Integer prefValue;
        boolean z3;
        String str;
        boolean z4;
        String str2;
        String strSubstring3;
        String name = vCardProperty.getName();
        Map<String, Collection<String>> parameterMap = vCardProperty.getParameterMap();
        List<String> valueList = vCardProperty.getValueList();
        byte[] byteValue = vCardProperty.getByteValue();
        if ((valueList == null || valueList.isEmpty()) && byteValue == null) {
            return;
        }
        String strTrim = valueList != null ? listToString(valueList).trim() : null;
        if (name.equals(VCardConstants.PROPERTY_VERSION)) {
            return;
        }
        if (name.equals(VCardConstants.PROPERTY_FN)) {
            if (!VCardConfig.isVersion40(this.mVCardType)) {
                this.mNameData.mFormatted = strTrim;
                return;
            }
            qyd qydVar = new qyd(strTrim, this.mNameData.getPreferredNamesCount());
            Integer prefValue2 = getPrefValue(parameterMap);
            if (prefValue2 != null) {
                qydVar.b = prefValue2.intValue();
            }
            this.mNameData.addFormattedName(qydVar);
            return;
        }
        if (name.equals(VCardConstants.PROPERTY_NAME)) {
            if (TextUtils.isEmpty(this.mNameData.mFormatted)) {
                this.mNameData.mFormatted = strTrim;
                return;
            }
            return;
        }
        if (name.equals(VCardConstants.PROPERTY_N)) {
            handleNProperty(valueList, parameterMap);
            return;
        }
        if (name.equals(VCardConstants.PROPERTY_SORT_STRING)) {
            this.mNameData.mSortString = strTrim;
            return;
        }
        if (name.equals(VCardConstants.PROPERTY_NICKNAME) || name.equals(VCardConstants.ImportOnly.PROPERTY_X_NICKNAME)) {
            addNickName(strTrim);
            return;
        }
        if (name.equals(VCardConstants.PROPERTY_SOUND)) {
            Collection<String> collection = parameterMap.get(VCardConstants.PARAM_TYPE);
            if (collection == null || !collection.contains("X-IRMC-N")) {
                return;
            }
            handlePhoneticNameFromSound(VCardUtils.constructListFromValue(strTrim, this.mVCardType));
            return;
        }
        int i4 = -1;
        boolean zEquals = false;
        if (name.equals(VCardConstants.PROPERTY_ADR)) {
            Iterator<String> it = valueList.iterator();
            while (it.hasNext()) {
                if (!TextUtils.isEmpty(it.next())) {
                    Collection<String> collection2 = parameterMap.get(VCardConstants.PARAM_TYPE);
                    if (collection2 != null) {
                        z4 = false;
                        loop1: while (true) {
                            strSubstring3 = null;
                            for (String str3 : collection2) {
                                String strD = ejuf.d(str3);
                                if (strD.equals("PREF")) {
                                    z4 = true;
                                } else if (strD.equals(VCardConstants.PARAM_TYPE_HOME)) {
                                    strSubstring3 = null;
                                    i4 = 1;
                                } else {
                                    if (strD.equals(VCardConstants.PARAM_TYPE_WORK) || ejuf.e(strD, VCardConstants.PARAM_EXTRA_TYPE_COMPANY)) {
                                        break;
                                    }
                                    if (!strD.equals(VCardConstants.PARAM_ADR_TYPE_PARCEL) && !strD.equals(VCardConstants.PARAM_ADR_TYPE_DOM) && !strD.equals(VCardConstants.PARAM_ADR_TYPE_INTL) && i4 < 0) {
                                        strSubstring3 = strD.startsWith("X-") ? str3.substring(2) : str3;
                                        i4 = 0;
                                    }
                                }
                            }
                            i4 = 2;
                        }
                        str2 = strSubstring3;
                    } else {
                        z4 = false;
                        str2 = null;
                    }
                    if (i4 < 0) {
                        i4 = 1;
                    }
                    if (VCardConfig.isVersion40(this.mVCardType)) {
                        handlePrefParameter(parameterMap, addPostal(i4, valueList, str2, false), this.preferredPostalPQueue);
                        return;
                    } else {
                        addPostal(i4, valueList, str2, z4);
                        return;
                    }
                }
            }
            return;
        }
        if (name.equals(VCardConstants.PROPERTY_EMAIL)) {
            Collection<String> collection3 = parameterMap.get(VCardConstants.PARAM_TYPE);
            if (collection3 != null) {
                z3 = false;
                str = null;
                for (String strSubstring4 : collection3) {
                    String strD2 = ejuf.d(strSubstring4);
                    if (strD2.equals("PREF")) {
                        z3 = true;
                    } else if (strD2.equals(VCardConstants.PARAM_TYPE_HOME)) {
                        i4 = 1;
                    } else if (strD2.equals(VCardConstants.PARAM_TYPE_WORK)) {
                        i4 = 2;
                    } else if (strD2.equals(VCardConstants.PARAM_TYPE_CELL)) {
                        i4 = 4;
                    } else if (i4 < 0) {
                        if (strD2.startsWith("X-")) {
                            strSubstring4 = strSubstring4.substring(2);
                        }
                        str = strSubstring4;
                        i4 = 0;
                    }
                }
            } else {
                z3 = false;
                str = null;
            }
            if (i4 < 0) {
                i4 = 3;
            }
            if (VCardConfig.isVersion40(this.mVCardType)) {
                handlePrefParameter(parameterMap, addEmail(i4, strTrim, str, false), this.preferredEmailPQueue);
                return;
            } else {
                addEmail(i4, strTrim, str, z3);
                return;
            }
        }
        if (name.equals(VCardConstants.PROPERTY_ORG)) {
            Collection<String> collection4 = parameterMap.get(VCardConstants.PARAM_TYPE);
            if (VCardConfig.isVersion40(this.mVCardType)) {
                prefValue = getPrefValue(parameterMap);
                z2 = false;
            } else {
                if (collection4 != null) {
                    Iterator<String> it2 = collection4.iterator();
                    while (it2.hasNext()) {
                        zEquals = it2.next().equals("PREF");
                    }
                }
                z2 = zEquals;
                prefValue = null;
            }
            handleOrgValue(1, valueList, parameterMap, z2, prefValue);
            return;
        }
        if (name.equals(VCardConstants.PROPERTY_TITLE)) {
            handleTitleValue(strTrim);
            return;
        }
        if (name.equals(VCardConstants.PROPERTY_ROLE)) {
            return;
        }
        if (name.equals(VCardConstants.PROPERTY_PHOTO) || name.equals(VCardConstants.PROPERTY_LOGO)) {
            if (VCardConfig.isVersion40(this.mVCardType)) {
                handleUriPhoto(vCardProperty);
                return;
            } else {
                handlePhoto(vCardProperty);
                return;
            }
        }
        if (!name.equals(VCardConstants.PROPERTY_TEL)) {
            if (name.equals(VCardConstants.PROPERTY_X_SKYPE_PSTNNUMBER)) {
                Collection<String> collection5 = parameterMap.get(VCardConstants.PARAM_TYPE);
                if (collection5 != null && collection5.contains("PREF")) {
                    zEquals = true;
                }
                addPhone(7, strTrim, null, zEquals);
                return;
            }
            Map<String, Integer> map = sImMap;
            if (map.containsKey(name)) {
                int iIntValue2 = map.get(name).intValue();
                Collection<String> collection6 = parameterMap.get(VCardConstants.PARAM_TYPE);
                if (collection6 != null) {
                    i = -1;
                    for (String str4 : collection6) {
                        if (str4.equals("PREF")) {
                            zEquals = true;
                        } else if (i < 0) {
                            if (ejuf.e(str4, VCardConstants.PARAM_TYPE_HOME)) {
                                i = 1;
                            } else if (ejuf.e(str4, VCardConstants.PARAM_TYPE_WORK)) {
                                i = 2;
                            }
                        }
                    }
                } else {
                    i = -1;
                }
                int i5 = i < 0 ? 1 : i;
                if (VCardConfig.isVersion40(this.mVCardType)) {
                    handlePrefParameter(parameterMap, addIm(iIntValue2, null, strTrim, i5, false), this.preferredImPQueue);
                    return;
                } else {
                    addIm(iIntValue2, null, strTrim, i5, zEquals);
                    return;
                }
            }
            String str5 = strTrim;
            if (name.equals(VCardConstants.PROPERTY_NOTE)) {
                addNote(str5);
                return;
            }
            if (name.equals(VCardConstants.PROPERTY_URL)) {
                if (this.mWebsiteList == null) {
                    this.mWebsiteList = new ArrayList(1);
                }
                this.mWebsiteList.add(new WebsiteData(str5));
                return;
            }
            if (name.equals(VCardConstants.PROPERTY_BDAY)) {
                this.mBirthday = new BirthdayData(str5);
                return;
            }
            if (name.equals(VCardConstants.PROPERTY_ANNIVERSARY)) {
                this.mAnniversary = new AnniversaryData(str5);
                return;
            }
            if (name.equals(VCardConstants.PROPERTY_X_PHONETIC_FIRST_NAME)) {
                this.mNameData.mPhoneticGiven = str5;
                return;
            }
            if (name.equals(VCardConstants.PROPERTY_X_PHONETIC_MIDDLE_NAME)) {
                this.mNameData.mPhoneticMiddle = str5;
                return;
            }
            if (name.equals(VCardConstants.PROPERTY_X_PHONETIC_LAST_NAME)) {
                this.mNameData.mPhoneticFamily = str5;
                return;
            }
            if (name.equals(VCardConstants.PROPERTY_IMPP)) {
                if (str5.startsWith("sip:")) {
                    handleSipCase(str5, parameterMap);
                    return;
                }
                return;
            } else if (name.equals(VCardConstants.PROPERTY_X_SIP)) {
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                handleSipCase(str5, parameterMap);
                return;
            } else if (name.equals(VCardConstants.PROPERTY_X_ANDROID_CUSTOM)) {
                handleAndroidCustomProperty(VCardUtils.constructListFromValue(str5, this.mVCardType));
                return;
            } else {
                if (ejuf.d(name).startsWith("X-")) {
                    if (this.mUnknownXData == null) {
                        this.mUnknownXData = new ArrayList();
                    }
                    this.mUnknownXData.add(new Pair<>(name, str5));
                    return;
                }
                return;
            }
        }
        if (!VCardConfig.isVersion40(this.mVCardType)) {
            strSubstring = strTrim;
            z = false;
        } else if (strTrim.startsWith("sip:")) {
            z = true;
            strSubstring = null;
        } else {
            if (strTrim.startsWith("tel:")) {
                try {
                    eagbVarA = eagb.a();
                    eaggVar = new eagg();
                } catch (eaga unused) {
                    strSubstring = null;
                }
                if (strTrim == null) {
                    throw new eaga(2, "The phone number supplied was null.");
                }
                if (strTrim.length() > 250) {
                    throw new eaga(5, "The string supplied was too long to parse.");
                }
                StringBuilder sb2 = new StringBuilder();
                String string3 = strTrim.toString();
                int iIndexOf = string3.indexOf(";phone-context=");
                String strGroup = "";
                if (iIndexOf == -1) {
                    strSubstring2 = null;
                } else {
                    int i6 = iIndexOf + 15;
                    if (i6 >= string3.length()) {
                        strSubstring2 = "";
                    } else {
                        int iIndexOf2 = string3.indexOf(59, i6);
                        strSubstring2 = iIndexOf2 != -1 ? string3.substring(i6, iIndexOf2) : string3.substring(i6);
                    }
                }
                if (strSubstring2 != null && (strSubstring2.length() == 0 || (!eagb.e.matcher(strSubstring2).matches() && !eagb.f.matcher(strSubstring2).matches()))) {
                    throw new eaga(2, "The phone-context value is invalid.");
                }
                if (strSubstring2 != null) {
                    if (strSubstring2.charAt(0) == '+') {
                        sb2.append(strSubstring2);
                    }
                    int iIndexOf3 = string3.indexOf("tel:");
                    sb2.append(string3.substring(iIndexOf3 >= 0 ? iIndexOf3 + 4 : 0, iIndexOf));
                } else {
                    Matcher matcher = eagb.b.matcher(string3);
                    if (matcher.find()) {
                        charSequenceSubSequence = string3.subSequence(matcher.start(), string3.length());
                        Matcher matcher2 = eagb.d.matcher(charSequenceSubSequence);
                        if (matcher2.find()) {
                            charSequenceSubSequence = charSequenceSubSequence.subSequence(0, matcher2.start());
                        }
                        Matcher matcher3 = eagb.c.matcher(charSequenceSubSequence);
                        if (matcher3.find()) {
                            charSequenceSubSequence = charSequenceSubSequence.subSequence(0, matcher3.start());
                        }
                    } else {
                        charSequenceSubSequence = "";
                    }
                    sb2.append(charSequenceSubSequence);
                }
                int iIndexOf4 = sb2.indexOf(";isub=");
                if (iIndexOf4 > 0) {
                    sb2.delete(iIndexOf4, sb2.length());
                }
                if (!eagb.g(sb2)) {
                    throw new eaga(2, "The string supplied did not seem to be a phone number.");
                }
                if (!eagbVarA.f(null) && (sb2.length() == 0 || !eagb.a.matcher(sb2).lookingAt())) {
                    throw new eaga(1, "Missing or invalid default region.");
                }
                Matcher matcher4 = eagb.g.matcher(sb2);
                if (matcher4.find() && eagb.g(sb2.substring(0, matcher4.start()))) {
                    int iGroupCount = matcher4.groupCount();
                    int i7 = 1;
                    while (true) {
                        if (i7 > iGroupCount) {
                            break;
                        }
                        if (matcher4.group(i7) != null) {
                            strGroup = matcher4.group(i7);
                            sb2.delete(matcher4.start(), sb2.length());
                            break;
                        }
                        i7++;
                    }
                }
                String str6 = strGroup;
                if (str6.length() > 0) {
                    if (str6 == null) {
                        throw null;
                    }
                    eaggVar.d = true;
                    eaggVar.e = str6;
                }
                eagd eagdVarB2 = eagbVarA.b(null);
                StringBuilder sb3 = new StringBuilder();
                try {
                    iJ = eagbVarA.j(sb2, eagdVarB2, sb3, eaggVar);
                } catch (eaga e) {
                    Matcher matcher5 = eagb.a.matcher(sb2);
                    int i8 = e.a;
                    if (i8 != 1) {
                        i2 = i8;
                    } else if (matcher5.lookingAt()) {
                        iJ = eagbVarA.j(sb2.substring(matcher5.end()), eagdVarB2, sb3, eaggVar);
                        if (iJ == 0) {
                            throw new eaga(1, "Could not interpret numbers after plus-sign.");
                        }
                    } else {
                        i2 = 1;
                    }
                    throw new eaga(i2, e.getMessage());
                }
                if (iJ != 0) {
                    Integer numValueOf = Integer.valueOf(iJ);
                    List list = (List) eagbVarA.h.get(numValueOf);
                    String str7 = list == null ? "ZZ" : (String) list.get(0);
                    if (!str7.equals(null)) {
                        if (!"001".equals(str7)) {
                            eagdVarB = eagbVarA.b(str7);
                        } else if (eagbVarA.i.contains(numValueOf)) {
                            eagx eagxVar = eagbVarA.j;
                            List list2 = (List) eafx.a().get(numValueOf);
                            if (list2 != null && !list2.contains("001")) {
                                throw new IllegalArgumentException(a.D(iJ, " calling code belongs to a geo entity"));
                            }
                            eagd eagdVarB3 = ((eagq) eagxVar.a.a(eagxVar.b.a(numValueOf))).a.b(numValueOf);
                            eagb.d(eagdVarB3, a.g(iJ, "Missing metadata for country code "));
                            eagdVarB = eagdVarB3;
                        } else {
                            eagdVarB = null;
                        }
                    }
                    if (sb3.length() >= 2) {
                        throw new eaga(4, "The string supplied is too short to be a phone number.");
                    }
                    if (eagdVarB != null) {
                        StringBuilder sb4 = new StringBuilder();
                        StringBuilder sb5 = new StringBuilder(sb3);
                        eagbVarA.k(sb5, eagdVarB, sb4);
                        int iH = eagbVarA.h(sb5, eagdVarB);
                        if (iH != 4 && iH != 2 && iH != 5) {
                            sb3 = sb5;
                        }
                    }
                    int length = sb3.length();
                    if (length < 2) {
                        throw new eaga(4, "The string supplied is too short to be a phone number.");
                    }
                    if (length > 17) {
                        throw new eaga(5, "The string supplied is too long to be a phone number.");
                    }
                    if (sb3.length() > 1 && sb3.charAt(0) == '0') {
                        eaggVar.f = true;
                        eaggVar.g = true;
                        int i9 = 1;
                        while (i9 < sb3.length() - 1 && sb3.charAt(i9) == '0') {
                            i9++;
                        }
                        if (i9 != 1) {
                            eaggVar.h = true;
                            eaggVar.i = i9;
                        }
                    }
                    long j = Long.parseLong(sb3.toString());
                    eaggVar.c = j;
                    if (j == 0) {
                        string2 = eaggVar.j;
                        if (string2.length() <= 0 && eaggVar.a) {
                            StringBuilder sb6 = new StringBuilder(20);
                            sb6.setLength(0);
                            int i10 = eaggVar.b;
                            sb = new StringBuilder();
                            if (eaggVar.g && (i3 = eaggVar.i) > 0) {
                                char[] cArr = new char[i3];
                                Arrays.fill(cArr, '0');
                                sb.append(new String(cArr));
                            }
                            sb.append(eaggVar.c);
                            sb6.append(sb.toString());
                            sb6.insert(0, i10).insert(0, '+');
                            string2 = sb6.toString();
                        }
                        strSubstring = string2;
                        if (strSubstring == null) {
                            strSubstring = ((String) ejxk.d(";").i(strTrim).get(0)).substring(4);
                        }
                    } else {
                        StringBuilder sb62 = new StringBuilder(20);
                        sb62.setLength(0);
                        int i102 = eaggVar.b;
                        sb = new StringBuilder();
                        if (eaggVar.g) {
                            char[] cArr2 = new char[i3];
                            Arrays.fill(cArr2, '0');
                            sb.append(new String(cArr2));
                        }
                        sb.append(eaggVar.c);
                        sb62.append(sb.toString());
                        sb62.insert(0, i102).insert(0, '+');
                        string2 = sb62.toString();
                        strSubstring = string2;
                        if (strSubstring == null) {
                        }
                    }
                } else {
                    eagb.l(sb2);
                    sb3.append((CharSequence) sb2);
                }
                eagdVarB = eagdVarB2;
                if (sb3.length() >= 2) {
                }
            }
            z = false;
        }
        if (z) {
            handleSipCase(strTrim, parameterMap);
            return;
        }
        if (strTrim.length() != 0) {
            Collection<String> collection7 = parameterMap.get(VCardConstants.PARAM_TYPE);
            Object phoneTypeFromStrings = VCardUtils.getPhoneTypeFromStrings(collection7, strSubstring);
            if (phoneTypeFromStrings instanceof Integer) {
                iIntValue = ((Integer) phoneTypeFromStrings).intValue();
                string = null;
            } else {
                string = phoneTypeFromStrings.toString();
                iIntValue = 0;
            }
            if (VCardConfig.isVersion40(this.mVCardType)) {
                handlePrefParameter(parameterMap, addPhone(iIntValue, strSubstring, string, false), this.preferredPhonePQueue);
                return;
            }
            if (collection7 != null && collection7.contains("PREF")) {
                zEquals = true;
            }
            addPhone(iIntValue, strSubstring, string, zEquals);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void consolidateFields() {
        this.mNameData.displayName = constructDisplayName();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ArrayList<ContentProviderOperation> constructInsertOperations(ContentResolver contentResolver, ArrayList<ContentProviderOperation> arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (isIgnorable()) {
            return arrayList;
        }
        int size = arrayList.size();
        ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.RawContacts.CONTENT_URI);
        Account account = this.mAccount;
        if (account != null) {
            builderNewInsert.withValue("account_name", account.name);
            builderNewInsert.withValue("account_type", this.mAccount.type);
        } else {
            builderNewInsert.withValue("account_name", null);
            builderNewInsert.withValue("account_type", null);
        }
        arrayList.add(builderNewInsert.build());
        iterateAllData(new qye(this, arrayList, size));
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String getBirthday() {
        BirthdayData birthdayData = this.mBirthday;
        if (birthdayData != null) {
            return birthdayData.mBirthday;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<VCardEntry> getChildlen() {
        return this.mChildren;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getDisplayName() {
        NameData nameData = this.mNameData;
        if (nameData.displayName == null) {
            nameData.displayName = constructDisplayName();
        }
        return this.mNameData.displayName;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<EmailData> getEmailList() {
        return this.mEmailList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<ImData> getImList() {
        return this.mImList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final NameData getNameData() {
        return this.mNameData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<NicknameData> getNickNameList() {
        return this.mNicknameList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<NoteData> getNotes() {
        return this.mNoteList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<OrganizationData> getOrganizationList() {
        return this.mOrganizationList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<PhoneData> getPhoneList() {
        return this.mPhoneList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<PhotoData> getPhotoList() {
        return this.mPhotoList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<PostalData> getPostalList() {
        return this.mPostalList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public List<Pair<String, String>> getUnknownXData() {
        return this.mUnknownXData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<WebsiteData> getWebsiteList() {
        return this.mWebsiteList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean isIgnorable() {
        qyf qyfVar = new qyf();
        iterateAllData(qyfVar);
        return qyfVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void iterateAllData(EntryElementIterator entryElementIterator) {
        entryElementIterator.onIterationStarted();
        entryElementIterator.onElementGroupStarted(this.mNameData.getEntryLabel());
        entryElementIterator.onElement(this.mNameData);
        entryElementIterator.onElementGroupEnded();
        iterateOneList(this.mPhoneList, entryElementIterator);
        iterateOneList(this.mEmailList, entryElementIterator);
        iterateOneList(this.mPostalList, entryElementIterator);
        iterateOneList(this.mOrganizationList, entryElementIterator);
        iterateOneList(this.mImList, entryElementIterator);
        iterateOneList(this.mPhotoList, entryElementIterator);
        iterateOneList(this.mWebsiteList, entryElementIterator);
        iterateOneList(this.mSipList, entryElementIterator);
        iterateOneList(this.mNicknameList, entryElementIterator);
        iterateOneList(this.mNoteList, entryElementIterator);
        iterateOneList(this.mAndroidCustomDataList, entryElementIterator);
        BirthdayData birthdayData = this.mBirthday;
        if (birthdayData != null) {
            entryElementIterator.onElementGroupStarted(birthdayData.getEntryLabel());
            entryElementIterator.onElement(this.mBirthday);
            entryElementIterator.onElementGroupEnded();
        }
        AnniversaryData anniversaryData = this.mAnniversary;
        if (anniversaryData != null) {
            entryElementIterator.onElementGroupStarted(anniversaryData.getEntryLabel());
            entryElementIterator.onElement(this.mAnniversary);
            entryElementIterator.onElementGroupEnded();
        }
        entryElementIterator.onIterationEnded();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        qyg qygVar = new qyg(this);
        iterateAllData(qygVar);
        return qygVar.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public VCardEntry(int i) {
        this(i, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static VCardEntry buildFromResolver(ContentResolver contentResolver) {
        Uri uri = ContactsContract.Contacts.CONTENT_URI;
        return null;
    }

    public VCardEntry(int i, Account account) {
        this.mNameData = new NameData();
        qyn qynVar = new qyn();
        this.prefComparator = qynVar;
        this.preferredPhonePQueue = new PriorityQueue<>(10, qynVar);
        this.preferredEmailPQueue = new PriorityQueue<>(10, qynVar);
        this.preferredPostalPQueue = new PriorityQueue<>(10, qynVar);
        this.preferredOrganizationPQueue = new PriorityQueue<>(10, qynVar);
        this.preferredImPQueue = new PriorityQueue<>(10, qynVar);
        this.preferredPhotoPQueue = new PriorityQueue<>(10, qynVar);
        this.preferredSipPQueue = new PriorityQueue<>(10, qynVar);
        this.mVCardType = i;
        this.mAccount = account;
    }
}
