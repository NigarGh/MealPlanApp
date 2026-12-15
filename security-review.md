Data & Privacy Permissions
I minimised permission request to only whats necesseary - Internet Permission
No other permissions like location, microphone or camera are required.
App does not gather any sensitive information like location, Device number or user details.
Does not store or share any information either.

Storage and Transmission Security
Data in Transit: All api request are done over a secure network ensuring use of secure network protocols.
Data at Rest: No sensitive data is stored by the app only information pulled from the API. It is stored temporarily in the ViewModel.

Compliance Assessment & Remediation
- Minimize Permission requests
- Minimize use of location and Sensitive data
- Use secure connections (HTTPS)


API Key Management
Currently API key is stored in the app's source code which means an attacker could decompile the app and find it.
To secure
To secure the api key the app would have to use Android Keystore and encrypt them using Tink Java
Would need to make sure to monitor the API usage to help detect any suspicious activity.

Input Validation
Though users can input anything themselves to send to the API ids are still collected and sent
so it would be important to validate the code sent and also validating the information received from the API too.

