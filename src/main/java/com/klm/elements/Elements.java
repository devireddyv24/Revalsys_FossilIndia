package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Elements {
	
	
	//Import file module elements
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlUploadFileType']")
	public WebElement File_Type_dropdown;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Courier Upload']")
	public WebElement dropown_value_courierupload;
	
	@FindBy(how = How.XPATH,using = "//*[text()='ProductCode Associate Categories Upload']")
	public WebElement dropown_value1_productcode;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$fudCustomers']")
	public WebElement File_Upload;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlFileType']")
	public WebElement File_Upload_type_dropdown;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSave']")
	public WebElement Import_btn;
	
	//view import file elements
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlFileType']")
	public WebElement File_Upload_dropdown_view_imports;
	
	
	//File upload configuration elements 
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlUploadFileType']")
	public WebElement Upload_Filetype_dropdown;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='xls/xlsx/CSV']")
	public WebElement dropdown_value_xls_xls_csv;
	
	@FindBy(how = How.XPATH,using = "//*[text()='xls/xlsx']")
	public WebElement dropdown_value1_xls_xlsx;
	
	@FindBy(how = How.XPATH,using = "//*[text()='xlsx']")
	public WebElement dropdown_value2_xlsx;
	
	@FindBy(how = How.XPATH,using = "//*[text()='xls']")
	public WebElement dropdown_value3_xls;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='CSV']")
	public WebElement dropdown_value4_CSV;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='FixedLength']")
	public WebElement dropdown_value5_fixedlength;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlTemplateFileType']")
	public WebElement Template_type_dropdown;
	
	@FindBy(how = How.XPATH,using = "//*[text()='New Template']")
	public WebElement dropdown_value_NewTemplate;
	
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$fudFileUpload']")
	public WebElement Fileupload_in_configuration;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSecondServiceName']")
	public WebElement Second_service_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSecondServicePath']")
	public WebElement Second_service_path;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsTablesRequired']")
	public WebElement IsTables_Required_checkbox;
	
	//Upload template column elements
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlUploadTemplate']")
	public WebElement Upload_Template_dropdown;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Product Upload']")
	public WebElement dropdown_value1_prodoductupload;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Courier Upload']")
	public WebElement dropdown_value2_courierupload;
	
	@FindBy(how = How.XPATH,using = "//*[text()='AWBNumber']")
	public WebElement dropdown_value3_Awbnumber;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Pincode Upload']")
	public WebElement dropdown_value4_pincode;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsPublished']")
	public WebElement publish_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsClientColumn']")
	public WebElement clientcolumn_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtClientColumnName']")
	public WebElement client_column_name;
	

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtColumnName']")
	public WebElement column_name;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsMandatory']")
	public WebElement Mandatory_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRequiredErrorDescription']")
	public WebElement Required_error_description;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtStartPosition']")
	public WebElement start_position;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMaxLength']")
	public WebElement Max_length;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMaxLengthErrorDescription']")
	public WebElement Max_length_error_description;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRangeMinimumValue']")
	public WebElement Range_Minimum_value;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRangeMaximumValue']")
	public WebElement Range_Maximum_value;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRangeErrorDescription']")
	public WebElement Range_Error_description;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtClassDataType']")
	public WebElement class_data_type;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsDateField']")
	public WebElement Date_field_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDateColumnName']")
	public WebElement Date_column_name;	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDateFormat']")
	public WebElement Date_format;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDateDefaultValue']")
	public WebElement Date_default_value;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDateFormatErrorDescripton']")
	public WebElement Date_format_error_description;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsNumericField']")
	public WebElement Numeric_field_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtNonNumericErrorDescription']")
	public WebElement non_numeric_error_description;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsMaster']")
	public WebElement Master_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMasterTablePosition']")
	public WebElement Master_Table_position;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMasterTableName']")
	public WebElement Master_Table_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMasterColumnIdName']")
	public WebElement Master_column_ID_name;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMasterColumnName']")
	public WebElement Master_column_name;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMasterDataType']")
	public WebElement Master_Data_type;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsMasterErrorRequired']")
	public WebElement Master_Error_Required_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMissingMasterErrorDescription']")
	public WebElement Missing_master_error_description;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRegularExpression']")
	public WebElement Regular_Expression;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRegularExpression2']")
	public WebElement Regular_Expression2;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRegularExpression3']")
	public WebElement Regular_Expression3;
		
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRegexErrorDescription']")
	public WebElement Regex_Error_description;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRegex2ErrorDescription']")
	public WebElement Regex2_Error_description;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRegex3ErrorDescription']")
	public WebElement Regex3_Error_description;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsStoreInSuccessTable']")
	public WebElement Store_Insuccess_table_checkbox;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsCustomRegex']")
	public WebElement custom_regex_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsCustomRegex2']")
	public WebElement custom_regex2_checkbox;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsCustomRegex3']")
	public WebElement custom_regex3_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsTrimColumnValue']")
	public WebElement Trim_columnvalue_checkbox;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsChildTable']")
	public WebElement child_Table_checkbox;
	

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtChildTableName']")
	public WebElement child_Table_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtChildTableColumnName']")
	public WebElement child_Table__column_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtChildTableParentIdColumnName']")
	public WebElement child_Table_parenID_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtChildTableOrder']")
	public WebElement child_Table_order;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtChildTableSplitValue']")
	public WebElement child_Table_split_value;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsUnique']")
	public WebElement unique_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsUniqueOrder']")
	public WebElement unique_order_checkbox;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsCustomMaster']")
	public WebElement custom_master_checkbox;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtUniQueorder']")
	public WebElement unique_orderID;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtCustomMasterTableName']")
	public WebElement Custom_master_Tablename;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtCustomMasterColumnIdName']")
	public WebElement Custom_master_ColumnID_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMissingCustomMasterErrorDescription']")
	public WebElement Missing_custom_master_Errordescription;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsCustomMasterErrorRequired']")
	public WebElement Custom_master_Errorrequired_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtCustomMasterColumnName']")
	public WebElement Custom_master_column_name;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtCustomMasterDataType']")
	public WebElement Custom_master_Datatype;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtChildTableParentDatatype']")
	public WebElement Child_Table_parent_Datatype;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsMainTable']")
	public WebElement Maintable_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkParentCheck']")
	public WebElement Parent_check_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtParentIdColumnName']")
	public WebElement ParentID_column_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtChildIdColumnName']")
	public WebElement ChildID_column_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtParentChildTableName']")
	public WebElement Parent_child_Tablename;
	
	
	//File upload type elements
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtFileUploadType']")
	public WebElement File_Upload_Type_Text_tfield;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtUploadSuccessPath']")
	public WebElement Uplaod_Success_Path;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtUploadErrorPath']")
	public WebElement Uplaod_Error_Path;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtUploadSuccessPrfix']")
	public WebElement Uplaod_success_prefix;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtUploadErrorPrefix']")
	public WebElement Uplaod_Error_prefix;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsCheckFileUploadHeader']")
	public WebElement check_fileuploader_header_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtClassBuilderName']")
	public WebElement class_builder_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtHeaderLineText']")
	public WebElement Header_line_text;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtTrailerLineText']")
	public WebElement  Trailer_line_text;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtHeaderDaysCount']")
	public WebElement  Header_days_count;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtHeaderDateFormat']")
	public WebElement  Header_date_format;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDateFormat']")
	public WebElement  date_format;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtFileExtenstion']")
	public WebElement  File_extension;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtUploadFileType']")
	public WebElement  Upload_file_Type;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsView']")
	public WebElement  View_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsPasswordGenerationRequired']")
	public WebElement  password_generation_required_checkbox;
	

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPasswordTypeGeneration']")
	public WebElement  password_type_generation;
		
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPasswordGenerationColumnName']")
	public WebElement  password_generation_columnname;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPasswordLength']")
	public WebElement  password_length;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtErrorDescriptionColumnName']")
	public WebElement  Error_description_columnname;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRecordIdColumnName']")
	public WebElement  RecordID_column_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtHeaderRecordText']")
	public WebElement  Header_record_text;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSuccessFileFolderName']")
	public WebElement  Success_file_foldername;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtErrorFileFolderName']")
	public WebElement  Error_file_foldername;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtTrailerRecordText']")
	public WebElement  Trailer_record_text;
	

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPageSize']")
	public WebElement  page_size;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSuccessTableName']")
	public WebElement  Success_table_name;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSuccessStoredProcedureName']")
	public WebElement  Success_stored_procedure_name;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsDeleteSuccessRecords']")
	public WebElement  Delete_success_records_checkbox;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsUploadProcessServiceRequired']")
	public WebElement  Uplaod_process_service_required_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRecordCounterColumnName']")
	public WebElement  Record_counter_columnname;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMaxErrorCount']")
	public WebElement  Max_errror_count;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtErrorCountColumnName']")
	public WebElement  Error_count_columnname;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDownloadFilePath']")
	public WebElement  Downlaod_filepath;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsDownloadFile']")
	public WebElement  Downlaod_file_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDecryptFilePath']")
	public WebElement  Decrypt_filepath;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtEncryptFilePath']")
	public WebElement  Encrypt_filepath;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDecimalColumnIndex']")
	public WebElement  Decimal_columnindex;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsEncrypt']")
	public WebElement  Encrypt_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsDecrypt']")
	public WebElement  Decrypt_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtEncryptFileExtension']")
	public WebElement  Encrypt_file_extension;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDecryptFileExtension']")
	public WebElement  Decrypt_file_extension;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtHeaderRecordCountStartPosition']")
	public WebElement  Header_record_count_startposition;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtHeaderRecordCountLength']")
	public WebElement  Header_record_count_length;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsStoreErrorRecordInSuccess']")
	public WebElement  Store_error_record_Insuccess_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsValidateDuplicateFile']")
	public WebElement  Validate_duplicate_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtFileUniquenessDays']")
	public WebElement  File_unique_days;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtEnableFTPFileStorage']")
	public WebElement  Enable_FTP_filestorage;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDestinationServerUserName']")
	public WebElement  Destination_server_username;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDestinationServerPassword']")
	public WebElement  Destination_server_password;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSourceDriver']")
	public WebElement  Source_driver;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDestinationDriver']")
	public WebElement  Destination_driver;
	

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDestinationFilePath']")
	public WebElement  Destination_filepath;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDeleteSourceFile']")
	public WebElement  Destination_sourcefile;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSourceFilePath']")
	public WebElement  Source_filepath;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDeleteSourceFile']")
	public WebElement  Delete_sourcefile;
		
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSourceUIFilePath']")
	public WebElement  Source_UI_filepath;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDownLoadFileExtension']")
	public WebElement  Download_file_extension;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtExtractUIFilePath']")
	public WebElement  Extract_UI_filepath;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtDelimiter']")
	public WebElement  Delimiter;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsCustomDelimiter']")
	public WebElement  Custom_Delimiter_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsTextFile']")
	public WebElement  Textfile_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsServiceMonitorRequired']")
	public WebElement  service_monitor_required_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtServiceName']")
	public WebElement  service_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRemoveSuccessColumnNames']")
	public WebElement  Remove_success_column_name;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRemoveErrorColumnNames']")
	public WebElement  Remove_error_column_name;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsCheckHeaderText']")
	public WebElement  check_header_text_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSecondServiceName']")
	public WebElement  second_service_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSecondServicePath']")
	public WebElement  second_service_path;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMainTableName']")
	public WebElement  main_table_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMainColumnIdName']")
	public WebElement  main_columnID_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtOnlinePriceLessarPercentageThanMRP']")
	public WebElement  Online_service_lesser_than_percentage;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsSecondServiceRequired']")
	public WebElement  Second_service_required_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsQuantityUpdateRequired']")
	public WebElement  Qualityupdate_required_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsProductUpdateRequired']")
	public WebElement  productupdate_required_checkbox;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsImageUpdateRequired']")
	public WebElement  Imageupdate_required_checkbox;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsStoreHeaderInSuccess']")
	public WebElement  Store_header_checkbox;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
}
