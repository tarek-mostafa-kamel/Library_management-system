    variable "aws_region" {
    default = "us-east-1"
    }

    variable "key_name" {
    description = "Existing EC2 Key Pair name"
    type        = string
    }

    variable "my_ip" {
    description = "Your public IP address in CIDR notation (e.g., 192.168.1.1/32)"//updated
    type        = string
    }