package com.sds.android.ttpod.component.p087d.p088a;

import android.content.Context;
import android.content.DialogInterface;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p085b.CheckableActionItem;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.core.audioeffect.AudioEffectCache;
import com.sds.android.ttpod.framework.modules.core.audioeffect.AudioEffectUtils;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.text.TTTextUtils;

/* renamed from: com.sds.android.ttpod.component.d.a.g */
/* loaded from: classes.dex */
public class MediaInfoEditDialog extends ScrollableDialog {

    /* renamed from: a */
    private View view3;

    /* renamed from: b */
    private EditText editText;

    /* renamed from: c */
    private EditText editText2;

    /* renamed from: d */
    private EditText editText3;

    /* renamed from: e */
    private EditText editText4;

    /* renamed from: f */
    private EditText editText5;

    /* renamed from: g */
    private EditText editText6;

    /* renamed from: h */
    private EditText editText7;

    public MediaInfoEditDialog(Context context, final MediaItem mediaItem, DialogInterface.OnDismissListener onDismissListener) {
        super(context);
        setupClickListeners(mediaItem);
        setTitle(R.string.media_info);
        setOKCancelButton(R.string.save, new OnClickListener<MediaInfoEditDialog>() { // from class: com.sds.android.ttpod.component.d.a.g.1
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void onClick(MediaInfoEditDialog mediaInfoEditDialog) {

                MediaInfoEditDialog.this.executeUpdateMediaItem(mediaItem);
            }
        }, R.string.cancel, (OnClickListener) null);
        setOnDismissListener(onDismissListener);
    }

    /* renamed from: a */
    private void setupClickListeners(final MediaItem mediaItem) {
        this.editText = bindViews(this.view3, R.id.title, R.string.media_info_label_title, R.string.media_info_hint_title, mediaItem.getTitle());
        this.editText2 = bindViews(this.view3, R.id.artist, R.string.media_info_label_artist, R.string.media_info_hint_artst, TTTextUtils.validateString(getContext(), mediaItem.getArtist()));
        this.editText3 = bindViews(this.view3, R.id.album, R.string.media_info_label_album, R.string.media_info_hint_album, TTTextUtils.validateString(getContext(), mediaItem.getAlbum()));
        this.editText4 = bindViews(this.view3, R.id.genre, R.string.media_info_label_genre, R.string.med_info_hint_genre, TTTextUtils.validateString(getContext(), mediaItem.getGenre()));
        this.editText5 = bindViews(this.view3, R.id.track, R.string.media_info_label_track, R.string.media_info_hint_track, String.valueOf(mediaItem.getTrack()));
        this.editText6 = bindViews(this.view3, R.id.year, R.string.media_info_label_year, R.string.media_info_hint_year, String.valueOf(mediaItem.getYear()));
        this.editText7 = bindViews(this.view3, R.id.comment, R.string.media_info_label_comment, R.string.media_info_hint_comment, mediaItem.getComment());
        this.editText5.setInputType(2);
        this.editText6.setInputType(2);
        this.editText6.setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
        this.view3.findViewById(R.id.genre_spinner).setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.d.a.g.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MediaInfoEditDialog.this.handleMediaItem(mediaItem);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void handleMediaItem(MediaItem mediaItem) {
        int i = 0;
        CheckableActionItem[] checkableActionItemArr = {new CheckableActionItem(0, R.string.media_info_genre_pop), new CheckableActionItem(1, R.string.media_info_genre_rock), new CheckableActionItem(2, R.string.media_info_genre_metal), new CheckableActionItem(3, R.string.media_info_genre_dance), new CheckableActionItem(4, R.string.media_info_genre_country), new CheckableActionItem(5, R.string.media_info_genre_jazz), new CheckableActionItem(6, R.string.media_info_genre_electronic), new CheckableActionItem(7, R.string.media_info_genre_classical), new CheckableActionItem(8, R.string.media_info_genre_bluce), new CheckableActionItem(9, R.string.media_info_genre_opera), new CheckableActionItem(10, R.string.media_info_genre_voice)};
        SingleChoiceListDialog singleChoiceListDialog = new SingleChoiceListDialog(getContext(), checkableActionItemArr, (OnClickListener<SingleChoiceListDialog>) null, (OnClickListener<SingleChoiceListDialog>) null);
        int i2 = -1;
        String obj = this.editText4.getText().toString();
        if (!TextUtils.isEmpty(obj)) {
            int length = checkableActionItemArr.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                CheckableActionItem checkableActionItem = checkableActionItemArr[i];
                if (!obj.equals(checkableActionItem.getNameValue())) {
                    i++;
                } else {
                    i2 = checkableActionItem.getStateValue();
                    break;
                }
            }
        }
        singleChoiceListDialog.setTitle(R.string.local_music_genre);
        singleChoiceListDialog.updateContent(i2);
        singleChoiceListDialog.setActionCallback2(new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.component.d.a.g.3
            @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
            /* renamed from: a */
            public void savePreferenceValue5(ActionItem actionItem, int i3) {
                MediaInfoEditDialog.this.editText4.setText(actionItem.getNameValue());
            }
        });
        singleChoiceListDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void executeUpdateMediaItem(MediaItem mediaItem) {
        String getEffectCacheFilePath = AudioEffectUtils.getEffectCacheFilePath(mediaItem);
        mediaItem.setTitle(this.editText.getText().toString());
        mediaItem.setArtist(buildText2(this.editText2.getText().toString()));
        mediaItem.setAlbum(buildText2(this.editText3.getText().toString()));
        mediaItem.setGenre(buildText2(this.editText4.getText().toString()));
        mediaItem.setComment(this.editText7.getText().toString());
        try {
            mediaItem.setTrack(Integer.valueOf(Integer.parseInt(this.editText5.getText().toString())));
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            mediaItem.setYear(Integer.valueOf(Integer.parseInt(this.editText6.getText().toString())));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        FileUtils.renameFile(getEffectCacheFilePath, AudioEffectUtils.getEffectCacheFilePath(mediaItem));
        executeSaveEffect(mediaItem);
        CommandCenter.getInstance().execute(new Command(CommandID.UPDATE_MEDIA_ITEM, mediaItem));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void executeSaveEffect(MediaItem mediaItem) {
        AudioEffectCache audioEffectCache;
        String m8403i = FileUtils.readStringFromFile(AudioEffectUtils.getEffectCacheFilePath(mediaItem));
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!StringUtils.isEmpty(m8403i)) {
            audioEffectCache = (AudioEffectCache) JSONUtils.fromJson(m8403i, AudioEffectCache.class);
            if (audioEffectCache == null) {
                audioEffectCache.setSongName(mediaItem.getArtist());
                audioEffectCache.setSingerName(mediaItem.getTitle());
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SAVE_EFFECT, mediaItem, audioEffectCache, false));
                return;
            }
            return;
        }
        audioEffectCache = null;
        if (audioEffectCache == null) {
        }
    }

    @Override // com.sds.android.ttpod.component.p087d.p088a.ScrollableDialog
    /* renamed from: b */
    protected View getViewValue(Context context) {
        this.view3 = View.inflate(context, R.layout.dialog_media_info_edit, null);
        return this.view3;
    }

    /* renamed from: a */
    private EditText bindViews(View view, int i, int i2, int i3, CharSequence charSequence) {
        View findViewById = view.findViewById(i);
        ((TextView) findViewById.findViewById(R.id.label)).setText(i2);
        EditText editText = (EditText) findViewById.findViewById(R.id.content);
        editText.setText(charSequence);
        editText.setHint(i3);
        return editText;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: b */
    public MediaInfoEditDialog getDialog() {
        return this;
    }

    /* renamed from: c */
    private String buildText2(String str) {
        if (getContext().getString(R.string.media_unknown).equals(str)) {
            return "<unknown>";
        }
        return str;
    }
}
